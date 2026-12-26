const grid = document.querySelector('#skills-grid');
const searchInput = document.querySelector('#skill-search');
const emptyState = document.querySelector('#empty-state');
const filterButtons = [...document.querySelectorAll('.filter-tab')];
let skills = [];
let activeCategory = 'All';
const palette = ['lime', 'coral', 'blue', 'yellow'];

function renderSkills() {
  const query = searchInput.value.trim().toLowerCase();
  const shown = skills.filter(skill => {
    const matchesCategory = activeCategory === 'All' || skill.category === activeCategory;
    const haystack = `${skill.name} ${skill.category} ${skill.description}`.toLowerCase();
    return matchesCategory && haystack.includes(query);
  });
  grid.innerHTML = shown.map((skill, index) => `<article class="skill-card"><div class="skill-card-top"><span class="skill-icon ${palette[index % palette.length]}" aria-hidden="true">${escapeHtml(skill.icon)}</span><span class="skill-category">${escapeHtml(skill.category)}</span></div><h3>${escapeHtml(skill.name)}</h3><p>${escapeHtml(skill.description)}</p><div class="skill-card-bottom"><span class="skill-level">${escapeHtml(skill.level)}</span><span class="skill-learners"><strong>${skill.learners}</strong> learning</span></div></article>`).join('');
  emptyState.hidden = shown.length > 0;
}

function escapeHtml(value) {
  return String(value).replace(/[&<>"']/g, char => ({'&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;'}[char]));
}

async function loadSkills() {
  try {
    const response = await fetch('/api/skills');
    if (!response.ok) throw new Error('Could not load skills');
    skills = await response.json();
    const allCount = filterButtons[0]?.querySelector('span');
    if (allCount) allCount.textContent = String(skills.length).padStart(2, '0');
    renderSkills();
  } catch {
    grid.innerHTML = '<p class="loading-state">Skills are taking a moment to load. Please refresh the page.</p>';
  }
}

filterButtons.forEach(button => button.addEventListener('click', () => {
  activeCategory = button.dataset.category;
  filterButtons.forEach(item => item.classList.toggle('active', item === button));
  renderSkills();
}));
searchInput.addEventListener('input', renderSkills);
document.addEventListener('keydown', event => {
  if (event.key === '/' && !['INPUT', 'TEXTAREA'].includes(document.activeElement.tagName)) {
    event.preventDefault(); searchInput.focus();
  }
  if (event.key === 'Escape' && document.activeElement === searchInput) {
    searchInput.value = ''; searchInput.blur(); renderSkills();
  }
});

const form = document.querySelector('#swap-form');
const message = document.querySelector('#form-message');
form.addEventListener('submit', async event => {
  event.preventDefault();
  if (!form.reportValidity()) return;
  const button = form.querySelector('button[type="submit"]');
  const label = button.querySelector('span');
  button.disabled = true;
  label.textContent = 'Sending...';
  message.textContent = '';
  message.classList.remove('error');
  const values = Object.fromEntries(new FormData(form));
  try {
    const response = await fetch('/api/submissions', {
      method: 'POST', headers: {'Content-Type': 'application/json'}, body: JSON.stringify(values)
    });
    const result = await response.json().catch(() => ({}));
    if (!response.ok) throw new Error(result.message || 'Please check your details and try again.');
    message.textContent = result.message || 'Thanks! Your swap profile has been saved.';
    form.reset();
  } catch (error) {
    message.textContent = error.message || 'We could not send that just now. Please try again.';
    message.classList.add('error');
  } finally {
    button.disabled = false;
    label.textContent = 'Find my match';
  }
});

loadSkills();
