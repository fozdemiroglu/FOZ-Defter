// Web dosyalarını (depo kökü) Capacitor'ın www klasörüne kopyalar. Service worker ve web manifest alınmaz.
import { cpSync, mkdirSync, rmSync, existsSync, readFileSync, writeFileSync } from 'node:fs';
import { join, dirname } from 'node:path';
import { fileURLToPath } from 'node:url';
const here = dirname(fileURLToPath(import.meta.url));
const root = join(here, '..', '..');
const www = join(here, '..', 'www');
rmSync(www, { recursive: true, force: true });
mkdirSync(www, { recursive: true });
const files = ['index.html', 'gizlilik.html', 'jsqr.js', 'vergi-takvimi.json', 'icon.svg', 'icon-192.png', 'icon-512.png'];
for (const f of files) {
  if (!existsSync(join(root, f))) throw new Error('Eksik dosya: ' + f);
  cpSync(join(root, f), join(www, f));
}
// Android'de uygulama sistem çubuklarının (durum çubuğu, sanal tuşlar) ARASINDA çizilir; altlarına girmez.
const ix = join(www, 'index.html');
const html = readFileSync(ix, 'utf8');
const fixed = html.replace('width=device-width,initial-scale=1,viewport-fit=cover', 'width=device-width,initial-scale=1');
if (fixed === html) throw new Error('viewport meta bulunamadı');
writeFileSync(ix, fixed);
console.log('www hazır:', files.join(', '));
