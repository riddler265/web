'use srtict'

import { drawPlane, centerX, centerY, division } from './methods/draw.js';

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
        form.action = window.location.href;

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
        log('Выберите R!');
    }
    
})

form.addEventListener('submit', function(event) {
    event.preventDefault();
    log('Submit!');
})

function log(log) {
    logger.textContent = saveLog(log);
}