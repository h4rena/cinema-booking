// Scroll to showings section
function scrollToShowings() {
    const showingsSection = document.getElementById('showings');
    if (showingsSection) {
        showingsSection.scrollIntoView({ 
            behavior: 'smooth',
            block: 'start'
        });
    }
}

// Date selector functionality
document.addEventListener('DOMContentLoaded', function() {
    const dateButtons = document.querySelectorAll('.date-btn');
    
    dateButtons.forEach(button => {
        button.addEventListener('click', function() {
            // Remove active class from all buttons
            dateButtons.forEach(btn => btn.classList.remove('active'));
            
            // Add active class to clicked button
            this.classList.add('active');
            
            // Here you would fetch showings for the selected date
            // For now, we'll just show a loading state
            loadShowingsForDate(this.textContent);
        });
    });
    
    // Time button functionality
    const timeButtons = document.querySelectorAll('.time-btn:not(.sold-out)');
    
    timeButtons.forEach(button => {
        button.addEventListener('click', function() {
            const time = this.textContent;
            const cinemaName = this.closest('.cinema-showing-item')
                .querySelector('.cinema-info h3').textContent;
            
            // Store booking info in sessionStorage
            sessionStorage.setItem('selectedTime', time);
            sessionStorage.setItem('selectedCinema', cinemaName);
            
            // Navigate to seat selection page (to be created)
            showNotification(`Séance de ${time} sélectionnée!`, 'success');
            
            // Uncomment when seat selection page is ready
            // setTimeout(() => {
            //     window.location.href = '/seats';
            // }, 1000);
        });
    });
    
    // Scroll animations
    const observerOptions = {
        threshold: 0.1,
        rootMargin: '0px 0px -100px 0px'
    };
    
    const observer = new IntersectionObserver(function(entries) {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('visible');
                observer.unobserve(entry.target);
            }
        });
    }, observerOptions);
    
    // Observe sections
    const sections = document.querySelectorAll('.showings-section, .related-movies');
    sections.forEach(section => observer.observe(section));
});

// Load showings for selected date
function loadShowingsForDate(dateText) {
    const cinemaShowings = document.querySelector('.cinema-showings');
    
    // Show loading state
    cinemaShowings.style.opacity = '0.5';
    
    // Simulate API call
    setTimeout(() => {
        cinemaShowings.style.opacity = '1';
        showNotification(`Séances chargées pour ${dateText}`, 'info');
        
        // In a real app, you would fetch data from the server
        // and update the showing times accordingly
    }, 500);
}

// Notification function (reuse from main.js or include here)
function showNotification(message, type = 'info') {
    const existingNotif = document.querySelector('.notification');
    if (existingNotif) {
        existingNotif.remove();
    }

    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.textContent = message;
    
    const colors = {
        success: '#4caf50',
        warning: '#ff9800',
        error: '#f44336',
        info: '#2196f3'
    };
    
    Object.assign(notification.style, {
        position: 'fixed',
        top: '100px',
        right: '20px',
        padding: '15px 25px',
        borderRadius: '8px',
        background: colors[type] || colors.info,
        color: 'white',
        fontWeight: '500',
        boxShadow: '0 4px 12px rgba(0,0,0,0.3)',
        zIndex: '10000',
        animation: 'slideIn 0.3s ease',
        maxWidth: '400px'
    });

    document.body.appendChild(notification);

    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

// Share movie functionality
function shareMovie() {
    if (navigator.share) {
        navigator.share({
            title: document.querySelector('.movie-title').textContent,
            text: document.querySelector('.movie-description').textContent,
            url: window.location.href
        }).then(() => {
            showNotification('Film partagé avec succès!', 'success');
        }).catch((error) => {
            console.log('Erreur de partage:', error);
        });
    } else {
        // Fallback: copy URL to clipboard
        navigator.clipboard.writeText(window.location.href).then(() => {
            showNotification('Lien copié dans le presse-papiers!', 'success');
        });
    }
}

// Add to favorites (would require backend implementation)
function addToFavorites() {
    // This would make an API call to save to user's favorites
    showNotification('Ajouté aux favoris!', 'success');
}

// Print movie details
function printMovieDetails() {
    window.print();
}

// Handle showing time expiration
function checkShowingTimes() {
    const timeButtons = document.querySelectorAll('.time-btn');
    const now = new Date();
    
    timeButtons.forEach(button => {
        const timeText = button.textContent;
        // Parse time and check if it's in the past
        // This is a simplified version
        const [hours, minutes] = timeText.split(':').map(Number);
        const showingTime = new Date();
        showingTime.setHours(hours, minutes, 0);
        
        if (showingTime < now) {
            button.classList.add('past-time');
            button.disabled = true;
            button.style.opacity = '0.5';
        }
    });
}

// Run checks on page load
document.addEventListener('DOMContentLoaded', function() {
    checkShowingTimes();
    
    // Update every minute
    setInterval(checkShowingTimes, 60000);
});

// Trailer modal functionality
function openTrailerModal(trailerUrl) {
    const modal = document.createElement('div');
    modal.className = 'trailer-modal';
    modal.innerHTML = `
        <div class="modal-overlay"></div>
        <div class="modal-content">
            <button class="modal-close">&times;</button>
            <iframe src="${trailerUrl}" 
                    frameborder="0" 
                    allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture" 
                    allowfullscreen>
            </iframe>
        </div>
    `;
    
    // Add styles
    const style = document.createElement('style');
    style.textContent = `
        .trailer-modal {
            position: fixed;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            z-index: 9999;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        
        .modal-overlay {
            position: absolute;
            top: 0;
            left: 0;
            right: 0;
            bottom: 0;
            background: rgba(0, 0, 0, 0.9);
        }
        
        .modal-content {
            position: relative;
            width: 90%;
            max-width: 1200px;
            aspect-ratio: 16/9;
            background: #000;
            border-radius: 8px;
            overflow: hidden;
            z-index: 1;
        }
        
        .modal-content iframe {
            width: 100%;
            height: 100%;
        }
        
        .modal-close {
            position: absolute;
            top: -40px;
            right: 0;
            background: transparent;
            border: none;
            color: white;
            font-size: 40px;
            cursor: pointer;
            z-index: 2;
            padding: 10px;
            line-height: 1;
        }
        
        .modal-close:hover {
            color: var(--primary-color);
        }
    `;
    
    document.head.appendChild(style);
    document.body.appendChild(modal);
    
    // Close modal functionality
    const closeBtn = modal.querySelector('.modal-close');
    const overlay = modal.querySelector('.modal-overlay');
    
    function closeModal() {
        modal.style.animation = 'fadeOut 0.3s ease';
        setTimeout(() => {
            modal.remove();
            style.remove();
        }, 300);
    }
    
    closeBtn.addEventListener('click', closeModal);
    overlay.addEventListener('click', closeModal);
    
    // ESC key to close
    document.addEventListener('keydown', function(e) {
        if (e.key === 'Escape') {
            closeModal();
        }
    });
}