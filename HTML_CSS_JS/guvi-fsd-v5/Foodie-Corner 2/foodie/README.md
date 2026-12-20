# Foodie Corner 4.0 • Student lab

Extract the full ZIP. Open index.html in a browser. Scroll to Revision table. Predict each result before opening its answer. No installation is needed to use the menu.

## Make your own version

1. Install Node.js 22 LTS with npm if needed. Open the extracted foodie folder in IntelliJ IDEA or VS Code. Keep a spare copy.
2. Open Terminal in the folder that contains package.json. Run `node -v` and `npm -v`. Both must print a version.
3. Run `npm ci` once with internet access. This installs the pinned tools from package-lock.json.
4. Run `npm run watch`. Keep this terminal open. Open index.html in your browser.
5. Edit theme.css or index.html. Save. Wait for the build. Refresh the browser. A refresh resets your practice order.
6. Stop the watcher with Ctrl+C. Run `npm run build` for a compact menu.css. Open index.html again to check it.

## Find the code

- index.html contains the page, the card template and the six revision questions.
- theme.css contains Tailwind v4 configuration and shared button styles. menu.css is generated. Direct edits to it disappear on rebuild.
- shop.js supplies the menu, theme switch, filter, bag and prices. You can leave it unchanged.
- The SVG files are local pictures. Keep them next to index.html.
- The separate single-file demo is a snapshot. Edit this project to change the shop.

## Independent challenge

Make a shop for a school festival. Use #175846 for the brand. Show four cards per row from 1280px at the default base size. Keep three at 1100px. Make all Add buttons say “Choose”. Test the smallest screen and both themes.

Hint after trying: change --color-ocean in theme.css. Add xl:grid-cols-4 to #menu. Edit the button in #card. Keep lg:grid-cols-3.

If a class has no effect, check that the watcher is running and refresh index.html. Only index.html is scanned. To introduce new utility names in shop.js, add @source "./shop.js"; to theme.css and write complete class names.
