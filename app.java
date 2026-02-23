document.addEventListener('DOMContentLoaded', () => {

    // --- Search Filter Logic ---
    const searchInput = document.getElementById('search-input');
    const communityItems = document.querySelectorAll('.community-item');

    if (searchInput) {
        searchInput.addEventListener('input', (e) => {
            const searchTerm = e.target.value.toLowerCase();
            
            communityItems.forEach(item => {
                const name = item.querySelector('.name').textContent.toLowerCase();
                if (name.includes(searchTerm)) {
                    item.style.display = 'flex';
                } else {
                    item.style.display = 'none';
                }
            });
        });
    }

    // --- Modal Logic ---
    const modal = document.getElementById('join-modal');
    const triggerBtns = document.querySelectorAll('.trigger-modal');
    const closeBtn = document.querySelector('.close-modal');

    // Open Modal
    triggerBtns.forEach(btn => {
        btn.addEventListener('click', (e) => {
            e.preventDefault();
            modal.classList.add('active');
        });
    });

    // Close Modal on Button
    if (closeBtn) {
        closeBtn.addEventListener('click', () => {
            modal.classList.remove('active');
        });
    }

    // Close Modal on Outside Click
    window.addEventListener('click', (e) => {
        if (e.target === modal) {
            modal.classList.remove('active');
        }
    });

    // --- Navigation Active State Toggle ---
    const navLinks = document.querySelectorAll('.nav-links a');
    
    navLinks.forEach(link => {
        link.addEventListener('click', function(e) {
            e.preventDefault(); // Prevent jump for dummy links
            
            // Remove active class from all
            navLinks.forEach(l => l.classList.remove('active'));
            
            // Add to clicked
            this.classList.add('active');
        });
    });

    // --- Simple Mobile Menu Toggle Alert (Optional UX enhancement) ---
    const mobileMenuBtn = document.querySelector('.mobile-menu-btn');
    if(mobileMenuBtn) {
        mobileMenuBtn.addEventListener('click', () => {
            alert('Mobile navigation menu would slide out here!');
        });
    }
});