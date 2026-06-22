// UI helpers: theme toggle, initials avatar, simple form validation
(function(){
  function setTheme(theme){
    document.documentElement.setAttribute('data-theme', theme);
    localStorage.setItem('theme', theme);
  }
  function toggleTheme(){
    const cur = document.documentElement.getAttribute('data-theme')||'dark';
    setTheme(cur==='dark' ? 'light':'dark');
  }
  document.addEventListener('DOMContentLoaded', function(){
    const saved = localStorage.getItem('theme')||'dark';
    setTheme(saved);
    document.querySelectorAll('.theme-toggle').forEach(btn=>btn.addEventListener('click', toggleTheme));

    // avatar initials
    document.querySelectorAll('[data-author]').forEach(el=>{
      const name = el.getAttribute('data-author')||'';
      const initials = name.split(' ').map(s=>s[0]).slice(0,2).join('').toUpperCase()||'A';
      el.textContent = initials;
    });

    // simple validation visual
    document.querySelectorAll('form').forEach(form=>{
      form.addEventListener('submit', e=>{
        const invalid = Array.from(form.querySelectorAll('[required]')).some(inp=>!inp.value.trim());
        if(invalid){
          e.preventDefault();
          form.querySelectorAll('[required]').forEach(inp=>{
            if(!inp.value.trim()) inp.style.boxShadow = '0 0 0 3px rgba(124,58,237,0.12)';
            setTimeout(()=>inp.style.boxShadow='',1200);
          })
        }
      })
    })
  })
})();
