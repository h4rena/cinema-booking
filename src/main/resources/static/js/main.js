// Navigation scroll effect
window.addEventListener('scroll', function() {
    const navbar = document.querySelector('.navbar');
    if (window.scrollY > 50) {
        navbar.classList.add('scrolled');
    } else {
        navbar.classList.remove('scrolled');
    }
});

// Smooth scroll
document.querySelectorAll('a[href^="#"]').forEach(anchor => {
    anchor.addEventListener('click', function (e) {
        e.preventDefault();
        const target = document.querySelector(this.getAttribute('href'));
        if (target) {
            target.scrollIntoView({
                behavior: 'smooth',
                block: 'start'
            });
        }
    });
});

// Movie card interactions
document.addEventListener('DOMContentLoaded', function() {
    // Trailer button functionality
    const playButtons = document.querySelectorAll('.btn-play');
    playButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.stopPropagation();
            // Récupérer le lien de la bande-annonce depuis le data attribute
            const movieCard = this.closest('.movie-card');
            const trailerLink = movieCard.dataset.trailerLink;
            if (trailerLink) {
                window.open(trailerLink, '_blank');
            }
        });
    });

    // Info button functionality
    const infoButtons = document.querySelectorAll('.btn-info');
    infoButtons.forEach(button => {
        button.addEventListener('click', function(e) {
            e.stopPropagation();
            const movieCard = this.closest('.movie-card');
            const movieId = movieCard.dataset.movieId;
            if (movieId) {
                window.location.href = `/movie/${movieId}`;
            }
        });
    });

    // Quick booking form
    const bookingForm = document.querySelector('.booking-form');
    if (bookingForm) {
        const searchButton = bookingForm.querySelector('.btn-search');
        searchButton?.addEventListener('click', function() {
            const movieSelect = bookingForm.querySelector('.form-select');
            const cinemaSelect = bookingForm.querySelectorAll('.form-select')[1];
            const dateInput = bookingForm.querySelector('.form-input');

            const movie = movieSelect?.value;
            const cinema = cinemaSelect?.value;
            const date = dateInput?.value;

            if (!movie || movie === 'Sélectionner un film') {
                showNotification('Veuillez sélectionner un film', 'warning');
                return;
            }

            if (!cinema || cinema === 'Sélectionner un cinéma') {
                showNotification('Veuillez sélectionner un cinéma', 'warning');
                return;
            }

            if (!date) {
                showNotification('Veuillez sélectionner une date', 'warning');
                return;
            }

            // Rediriger vers la page des séances
            window.location.href = `/showings?movie=${movie}&cinema=${cinema}&date=${date}`;
        });
    }
});

// Notification system
function showNotification(message, type = 'info') {
    // Supprimer les notifications existantes
    const existingNotif = document.querySelector('.notification');
    if (existingNotif) {
        existingNotif.remove();
    }

    // Créer la notification
    const notification = document.createElement('div');
    notification.className = `notification notification-${type}`;
    notification.textContent = message;
    
    // Styles
    Object.assign(notification.style, {
        position: 'fixed',
        top: '100px',
        right: '20px',
        padding: '15px 25px',
        borderRadius: '8px',
        background: type === 'warning' ? '#ff9800' : type === 'error' ? '#f44336' : '#4caf50',
        color: 'white',
        fontWeight: '500',
        boxShadow: '0 4px 12px rgba(0,0,0,0.3)',
        zIndex: '10000',
        animation: 'slideIn 0.3s ease',
        maxWidth: '400px'
    });

    document.body.appendChild(notification);

    // Retirer après 3 secondes
    setTimeout(() => {
        notification.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => notification.remove(), 300);
    }, 3000);
}

// Animation d'apparition pour les cartes de films
const observerOptions = {
    threshold: 0.1,
    rootMargin: '0px 0px -50px 0px'
};

const observer = new IntersectionObserver(function(entries) {
    entries.forEach(entry => {
        if (entry.isIntersecting) {
            entry.target.style.opacity = '0';
            entry.target.style.transform = 'translateY(30px)';
            
            setTimeout(() => {
                entry.target.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
                entry.target.style.opacity = '1';
                entry.target.style.transform = 'translateY(0)';
            }, 100);
            
            observer.unobserve(entry.target);
        }
    });
}, observerOptions);

// Observer les cartes de films
document.addEventListener('DOMContentLoaded', function() {
    const movieCards = document.querySelectorAll('.movie-card');
    movieCards.forEach((card, index) => {
        card.style.transitionDelay = `${index * 0.1}s`;
        observer.observe(card);
    });

    const experienceCards = document.querySelectorAll('.experience-card');
    experienceCards.forEach((card, index) => {
        card.style.transitionDelay = `${index * 0.1}s`;
        observer.observe(card);
    });
});

// Ajouter les styles d'animation
const style = document.createElement('style');
style.textContent = `
    @keyframes slideIn {
        from {
            transform: translateX(100%);
            opacity: 0;
        }
        to {
            transform: translateX(0);
            opacity: 1;
        }
    }
    
    @keyframes slideOut {
        from {
            transform: translateX(0);
            opacity: 1;
        }
        to {
            transform: translateX(100%);
            opacity: 0;
        }
    }
`;
document.head.appendChild(style);

// Date input - définir la date minimum à aujourd'hui
document.addEventListener('DOMContentLoaded', function() {
    const dateInput = document.querySelector('.form-input[type="date"]');
    if (dateInput) {
        const today = new Date().toISOString().split('T')[0];
        dateInput.setAttribute('min', today);
        dateInput.value = today;
    }
});

// Mobile menu toggle (pour responsive)
const navToggle = document.createElement('div');
navToggle.className = 'nav-toggle';
navToggle.innerHTML = '☰';
navToggle.style.cssText = 'display: none; font-size: 28px; cursor: pointer; color: white;';

if (window.innerWidth <= 768) {
    const navContainer = document.querySelector('.nav-container');
    navContainer?.insertBefore(navToggle, navContainer.querySelector('.nav-actions'));
    navToggle.style.display = 'block';

    navToggle.addEventListener('click', function() {
        const navMenu = document.querySelector('.nav-menu');
        navMenu.style.display = navMenu.style.display === 'flex' ? 'none' : 'flex';
    });
}