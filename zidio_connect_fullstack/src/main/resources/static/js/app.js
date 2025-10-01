
const pages = ['home','auth','student','recruiter','admin'];
function show(id){pages.forEach(p=>document.getElementById(p).classList.remove('active'));document.getElementById(id).classList.add('active');}
show('home');

// API base
const API = '/api';

// Auth actions
document.getElementById('btn-register').onclick = async ()=>{
  const name=document.getElementById('reg-name').value;
  const email=document.getElementById('reg-email').value;
  const password=document.getElementById('reg-password').value;
  const role=document.getElementById('reg-role').value;
  const res = await fetch(API+'/auth/register',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({name,email,password,role})});
  const j=await res.json();
  alert(j.message||j.error || JSON.stringify(j));
};

document.getElementById('btn-login').onclick = async ()=>{
  const email=document.getElementById('login-email').value;
  const password=document.getElementById('login-password').value;
  const res = await fetch(API+'/auth/login',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({email,password})});
  const j=await res.json();
  if(res.ok){ sessionStorage.setItem('zidio_user', JSON.stringify(j.user)); document.getElementById('auth-msg').textContent='Logged in as '+j.user.name; loadJobs(); show('student'); }
  else { document.getElementById('auth-msg').textContent = j.error || 'login failed'; }
};

// Jobs
async function loadJobs(){
  const res = await fetch(API+'/jobs');
  const jobs = await res.json();
  const ul = document.getElementById('jobs-list'); ul.innerHTML='';
  const sel = document.getElementById('apply-job'); sel.innerHTML='';
  jobs.forEach(j=>{ const li=document.createElement('li'); li.innerHTML=`<strong>${j.title}</strong> — ${j.company} <br/> ${j.description || ''}`; ul.appendChild(li); const opt=document.createElement('option'); opt.value=j.id; opt.textContent=j.title+' — '+j.company; sel.appendChild(opt); });
}

// Post job
document.getElementById('btn-post').onclick = async ()=>{
  const title=document.getElementById('job-title').value;
  const company=document.getElementById('job-company').value;
  const desc=document.getElementById('job-desc').value;
  const res = await fetch(API+'/jobs',{method:'POST',headers:{'Content-Type':'application/json'},body:JSON.stringify({title,company,description:desc})});
  const j=await res.json();
  if(res.ok){ document.getElementById('post-msg').textContent='Posted'; loadJobs(); } else document.getElementById('post-msg').textContent = 'Error';
};

// Apply
document.getElementById('btn-apply').onclick = async ()=>{
  const sel = document.getElementById('apply-job'); const jobId = sel.value;
  const user = JSON.parse(sessionStorage.getItem('zidio_user')||'null');
  if(!user) return alert('login as student first');
  const file = document.getElementById('apply-resume').files[0];
  if(!file) return alert('select resume file');
  const fd = new FormData(); fd.append('jobId', jobId); fd.append('userId', user.id); fd.append('resume', file);
  const res = await fetch(API+'/applications/apply',{method:'POST', body: fd});
  const j=await res.json();
  if(res.ok) document.getElementById('apply-msg').textContent = j.message || 'applied';
  else document.getElementById('apply-msg').textContent = 'error';
};

// Admin: list users (simple fetch from H2 console not exposed, so we will show placeholder)
document.getElementById('admin-users').textContent = 'For demo: use H2 console at /h2-console (jdbc:h2:file:./data/zidio_db) to view users.';

// load initial jobs
loadJobs();
