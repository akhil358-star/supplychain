import axios from 'axios';
const loadBtn = document.getElementById('load');
loadBtn.addEventListener('click', async ()=>{
  try{
    const res = await axios.get('http://localhost:8080/api/products');
    const data = res.data;
    const list = document.getElementById('products'); list.innerHTML='';
    data.forEach(p=>{
      const li = document.createElement('li');
      li.className='list-group-item';
      li.textContent = `${p.id} - ${p.name} (qty: ${p.quantity}) - $${p.price}`;
      list.appendChild(li);
    });
  }catch(e){ alert('Failed to fetch products'); }
});
