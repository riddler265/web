import { drawPlane, centerX, centerY, division } from './methods/draw.js';
import { validateX, validateY, validateR } from './methods/validate.js';


const canvas = document.getElementById('coordinatePlane')
const form = document.getElementById('form');
const logger = document.querySelector('#logger p');

drawPlane(1);

canvas.addEventListener('click', event => {

    const box = canvas.getBoundingClientRect();
    const k = canvas.width / box.width;
    const x = ((event.clientX - box.left) * k - centerX) / division;
    const y = (centerY - (event.clientY - box.top) * k) / division;
    const r = form.elements.R.value;

    if (r) {
        const data = {
        x: x,
        y: y,
        r: r,
        source: 'canvas'
        }

        const form = document.createElement('form');
        form.method = 'get';
        form.action = CONTROLLER_URL;

        for (const [name, value] of Object.entries(data)) {
            const i = document.createElement('input');
            i.type = 'hidden';
            i.name = name;
            i.value = value;
            form.appendChild(i);
        }

        document.body.appendChild(form);
        form.submit();

    } else {
        log('Выберите корректное значение R!');
    }
    
})

form.addEventListener('submit', function(event) {
    event.preventDefault();
    try {
        const formData = new FormData(this);
        const x = validateX(formData.get('X'));
        const y = validateY(formData.get('Y'));
        const r = validateR(formData.get('R'));

        form.submit();
    } catch (e) {
        log(e.message);
    }
})

function log(log) {
    logger.textContent = log;
}