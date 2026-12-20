# Foodie Corner 4.0 | Advanced Tailwind CSS
## Two-hour Zoom script • 110 minutes of class and a 10-minute break

**Before class** — Extract the ZIP. Follow README.md through step 4. Share the editor and browser side by side. Set the browser zoom to 100%. Keep the standalone demo open in another tab as a backup. Use the project tab for edits. Let students who cannot install npm use the demo and predict the results in chat.

**Teaching method** — Ask for a prediction before each change. Give everyone 15 seconds. Ask one student to explain the result. Restore each experiment before you start the next one. JavaScript is supplied. Students only need to edit HTML and CSS.

## 00–08 | Take an order

**Say** “Imagine your friend opens a small pizza shop near your college. At lunch, students use phones. At night, the cashier uses a laptop. Your friend can afford one menu. Can one page work for both?”

**Show** Open the menu. Click Mild. Add a Margherita. Click Spicy. Ask, “My pizza disappeared. Did we lose my order?” Wait. Open Bag. Show ₹199. Close the bag. Select All.

**Explain** “The filter changes the pizzas on display. The bag remembers what I chose. JavaScript keeps the count. Tailwind controls how the page looks. Today we will change the design while the same shop keeps working.”

**Ask** “What should we fix first if a phone shows three tiny cards?” Accept answers about space, readability and fewer columns. Refresh to empty the bag.

## 08–18 | Follow one class from the editor to the browser

**Do** Open index.html. Find the heading “Our menu”. Point to text-4xl. Change it to text-2xl. Save. Show the watch terminal. Refresh. Restore text-4xl.

**Say** “We gave the heading a size label. Tailwind reads the label and writes a CSS rule. The browser reads that rule from menu.css. Which file should we edit next time?”

**Answer** “Edit the class in index.html. For a shared design rule, edit theme.css.”

Open theme.css and read the first two lines.

- `@import "tailwindcss" source(none);` loads Tailwind and switches off automatic file discovery.
- `@source "./index.html";` tells the builder where to look for utility names in this project.

**Checkpoint** Ask students to type SMALLER in chat when the heading changes. If nothing changes, check that they opened the extracted index.html, saved the edit and ran the watcher. The watcher rebuilds CSS. Students still refresh the page.

## 18–33 | Customise the shop colours

**Say** “The owner calls us. ‘I want green on every blue sign by lunch.’ Would you like to search through every pizza card? Think of a paint tin marked Ocean. All the painters use that tin. We can change the paint once.”

**Do** In theme.css, find the following block. Explain each name aloud.

```css
@theme {
  --color-ivory: #EAE6DE;
  --color-ocean: #226192;
  --color-coral: #EF8557;
  --color-ink: #11273B;
}
```

“@theme gives Tailwind our design choices. The color part tells Tailwind this is a colour. Ocean is our name. The number after the hash selects the shade. bg-ocean paints a background. text-ocean would paint letters.”

1. Find bg-ocean in the banner in index.html.
2. Find bg-ocean inside .action in theme.css.
3. Ask, “If I change Ocean, will the orange dot in the logo change too?”
4. Replace #226192 with #175846. Save and refresh in light mode.
5. Ask students to point out the green banner, Bag button and Add buttons. The logo dot still uses text-coral.
6. Restore #226192. Let students choose a different colour for the dot only. Change text-coral to text-ocean, test, then undo.

**Common question** “Where is tailwind.config.js?” Say, “This project uses Tailwind 4.1.13. We configure our colours in CSS with @theme. You may see a JavaScript configuration file in older projects.”

## 33–47 | Switch the lights off

**Say** “A customer opens the menu in a dark room. The white cards feel bright. What needs to change so we can still read the prices?”

**Do** Click Dark mode. Compare the background, cards, price and banner. Ask students why the banner stays blue. Inspect the opening html tag in the browser’s Elements panel. Click the switch again. Show the class appearing and disappearing.

```css
@custom-variant dark (&:where(.dark, .dark *));
```

“Read this as a rule. Use the dark styles when this element or a parent has the dark class. Our button changes that class on the root element. The root contains the page.”

Find these classes on the body.

```html
class="bg-ivory text-ink dark:bg-ink dark:text-white"
```

“Start with a pale page and dark letters. When the dark rule is active, use a dark page and white letters. The colon means ‘apply this style when the condition is true’.”

**Experiment** Add dark:bg-slate-800 to the banner. Save and refresh. Switch modes again. Ask, “Which rule changed the banner?” Remove that new class. Show the same dark utility on the card. Explain that cards have their own background, so changing the body alone cannot repaint them.

**Check** “What happens if we remove dark:text-white from the body?” Let students predict poor contrast. Keep the readable version. Explain that refreshing the practice page resets the switch.

## 47–55 | Make the menu fit a phone

**Say** “Imagine a shelf. On a narrow shelf, put one pizza box in each row. When the shelf gets wider, place two side by side. The boxes stay the same. The shelf controls the arrangement.”

Find id="menu". Read the classes from left to right.

```html
<div id="menu" class="grid grid-cols-1 gap-6 sm:grid-cols-2 lg:grid-cols-3"></div>
```

- grid starts a grid on the parent. Its direct children become grid items.
- grid-cols-1 gives us one column to start.
- gap-6 gives the cards space between rows and columns.
- sm:grid-cols-2 sets two columns from 40rem.
- lg:grid-cols-3 sets three columns from 64rem.

**Do** Open browser developer tools. Turn on the device toolbar. Select Responsive. Change the width in CSS pixels. At the default 16px base, try 390, 639, 640, 1023 and 1024. Expect 1, 1, 2, 2 and 3 columns.

**Ask** “Does sm mean phones only?” Answer, “It means from this width upwards. A later matching size rule can change it again.” Ask students to predict the row count for six pizzas at 700px. Answer after the break.

## 55–65 | Break

Leave the menu at 700px with All selected. Display the question in Zoom chat.

## 65–77 | A layout challenge

**Say** “Six pizzas, two in each row. We need three rows. Now a student asks for larger pictures on a tablet. Can we delay the second column?”

1. Change sm:grid-cols-2 to md:grid-cols-2. Keep the large rule.
2. At 700px, show one column. At 768px, show two. At 1100px, show three.
3. Restore sm:grid-cols-2.
4. Ask students to add xl:grid-cols-4. Compare 1279px and 1280px. Six cards now fill a row of four and a row of two. Undo.
5. Find flex flex-wrap on the header. Narrow the window. Show how the controls move onto another line when needed.

**Explain** “We chose Grid for rows and columns of dishes. Inside each card, Flexbox puts the price and button on one line. justify-between spreads them apart. items-center lines up their centres.” Point to mt-auto on the price row. “It takes up spare space above this row so the buttons line up when descriptions differ.”

## 77–92 | Make one card serve six pizzas

**Say** “The owner wants every Add button to say ‘Choose pizza’. How many edits should we make?” Take a vote between one and six.

**Do** Search for + Add. Change it to Choose pizza inside the template. Save and refresh. Show all six. Filter to Mild. Show the same change. Undo.

**Explain** “A template is like an empty lunch order form. It has a space for the name, a price and a picture. A template waits until someone makes a copy.”

Open shop.js for a guided reading only. Trace the first row.

1. “Margherita is the name. 199 is the price. Mild is the group.”
2. “renderMenu checks the filter. If the pizza qualifies, cloneNode(true) copies the whole card.”
3. “textContent fills the heading and price. image.src selects a drawing.”
4. “append puts the finished card into the grid. Now the browser can show it.”

**Second experiment** Find .action in theme.css. Change rounded-full to rounded-lg. Save and refresh. Open the bag. Ask, “Why did Back to menu change too?” Show class="action" on all three kinds of button. Restore rounded-full.

“@layer components holds our shared styles. @apply combines Tailwind utilities into a named CSS rule. The template reuses a structure. The action class reuses a look. The filter buttons use .chip, so they kept their shape.”

## 92–105 | Hover, keyboard focus and motion

**Say** “A customer has a mouse. Another has a keyboard. A third taps a phone. How will each person know where to press?”

1. Hover over Add. Find hover:bg-ink and transition-colors in .action. “Hover selects the new colour. The transition controls how it changes.” Move away.
2. Hover over the price. Show the pizza growing. Find group on article and motion-safe:group-hover:scale-110 on the image. “The parent listens for the pointer. Its child grows to 110 percent. The price itself stays still.”
3. Change scale-110 to scale-125. Save and refresh. Compare the crop. Restore scale-110.
4. Explain motion-safe:transition-transform and motion-safe:duration-300. “The size change takes 300 milliseconds when motion is allowed. With reduced motion enabled, this zoom is skipped.”
5. Press Tab until Add has a visible outline. Press Enter. Watch the bag count. Use Shift+Tab to go back. Point to :focus-visible and outline-offset-4 in theme.css. “The gap helps us see the outline.”
6. Ask students on touch screens to tap Add without hovering. The button is always available.

**Ask** “If I keep transition-colors and remove the hover colour, will the transition choose a new colour?” Answer, “No. A transition controls the change. We must supply the new value.”

## 105–116 | Check the shop before sharing

**Say** “You are the test team. Try to prove the shop made a mistake. Write your expected total before you open the bag.”

Refresh to start empty. Ask one student to call out each action and another to calculate.

| Action | Expected result |
|---|---|
| Open Bag, then close it | Empty, ₹0 |
| Add two Margheritas | 2 × ₹199 = ₹398 |
| Choose Spicy | Three spicy cards. Bag still holds two pizzas |
| Add Tandoori Paneer | Three items. ₹398 + ₹299 = ₹697 |
| Open Bag and remove one Margherita | Two items. ₹498 |
| Press Escape | Dialog closes. Focus returns to Bag |
| Remove the last two items | Empty, ₹0 |

“Why is the total still correct after filtering? The list we show and the quantities we keep have different jobs.”

**Inspect** Check both themes at 390px. Look for horizontal scrolling and clipped prices. Show aria-pressed on the filter and aria-label on Add. Explain that a screen reader can identify which pizza the button adds. The picture has empty alt text because the nearby name and description already identify the dish.

**Build** Stop the watcher with Ctrl+C. Run `npm run build`. Show menu.css. “The build produces compact CSS for the browser. To share the working shop, keep index.html, menu.css, shop.js and the SVG files together. This classroom shop has no payment system or order server.”

## 116–120 | Exit ticket

Ask students to answer in chat before opening the Revision table.

1. “Which edit changes the shop blue everywhere?” Change --color-ocean in @theme.
2. “Which element controls the column count?” The menu grid parent.
3. “Which edit changes only the Add button wording?” Edit the button inside #card.
4. “How can you order without a mouse?” Tab to Add and press Enter.

**Close** “Today you changed the same shop for different people and screens. For homework, complete the school festival challenge in README.md. Send two screenshots at 390px and 1280px. Explain one rule that changed between them.”
