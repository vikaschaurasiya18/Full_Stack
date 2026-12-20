// Supplied behaviour. Students can learn the CSS without editing this file.
const pizzas = [
  ['Margherita', 'Tomato, basil and mozzarella', 199, 'Mild', '#f6ceb1'],
  ['Tandoori Paneer', 'Paneer, chilli and green capsicum', 299, 'Spicy', '#c2dcd1'],
  ['Golden Corn', 'Sweet corn, olives and cheese', 249, 'Mild', '#f6dfa7'],
  ['Chilli Garden', 'Tomato, chilli and olives', 269, 'Spicy', '#d4d9ef'],
  ['Paneer Pesto', 'Paneer, basil and tomato', 289, 'Mild', '#f4c8c6'],
  ['Firecracker', 'Corn, chilli and green capsicum', 279, 'Spicy', '#bedced']
];
const get = selector => document.querySelector(selector);
const counts = pizzas.map(() => 0);

get('#mode').onclick = event => {
  const active = document.documentElement.classList.toggle('dark');
  event.currentTarget.setAttribute('aria-pressed', active);
};

function renderMenu(filter) {
  get('#menu').replaceChildren();
  pizzas.forEach(([name, description, price, heat, colour], i) => {
    if (filter !== 'All' && filter !== heat) return;
    const card = get('#card').content.cloneNode(true);
    const image = card.querySelector('img');
    image.src = 'pizza' + i + '.svg';
    image.parentElement.style.backgroundColor = colour;
    card.querySelector('span').textContent = heat;
    card.querySelector('h3').textContent = name;
    card.querySelector('p').textContent = description;
    card.querySelector('strong').textContent = '₹' + price;
    const add = card.querySelector('button');
    add.setAttribute('aria-label', 'Add ' + name);
    add.onclick = () => {
      counts[i]++;
      updateBag();
      get('#notice').textContent = name + ' added. Quantity ' + counts[i];
    };
    get('#menu').append(card);
  });
}
const filters = document.querySelectorAll('[data-filter]');
filters.forEach(button => {
  button.onclick = () => {
    filters.forEach(other => other.setAttribute('aria-pressed', other === button));
    renderMenu(button.dataset.filter);
    get('#notice').textContent = get('#menu').childElementCount + ' pizzas shown';
  };
});

function updateBag() {
  let cost = 0;
  let quantity = 0;
  get('#items').replaceChildren();
  counts.forEach((count, i) => {
    if (!count) return;
    const [name, , price] = pizzas[i];
    cost += count * price;
    quantity += count;
    const row = document.createElement('div');
    row.textContent = name + ' × ' + count + ' = ₹' + count * price + ' ';
    const remove = document.createElement('button');
    remove.className = 'chip';
    remove.textContent = '− 1';
    remove.setAttribute('aria-label', 'Remove one ' + name);
    remove.onclick = () => {
      counts[i]--;
      updateBag();
      (get('#items button') || get('dialog form button')).focus();
    };
    row.append(remove);
    get('#items').append(row);
  });
  if (!quantity) get('#items').textContent = 'Your bag is empty.';
  get('#bag').textContent = 'Bag (' + quantity + ')';
  get('#total').textContent = 'Total ₹' + cost;
}
get('#bag').onclick = () => get('dialog').showModal();
renderMenu('All');
updateBag();
