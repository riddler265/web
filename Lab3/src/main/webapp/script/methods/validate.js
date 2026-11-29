import Decimal from 'https://cdn.jsdelivr.net/npm/decimal.js@10.4.3/+esm';

const availableR = [1, 2, 3, 4, 5];
const availableX = [-2, -1.5, -1, -0.5, 0, 0.5, 1, 1.5, 2];

export function validateX(x) {
    for (let i = 0; i < availableX.length; i++) {
        if (x === availableX[i]) return Number(x);
    } throw new Error('Неподходящее значение параметра Y!');
}

export function validateY(y) {
    const lowBound = new Decimal(-5);
    const upBound = new Decimal(3);

    try {
        const validY = new Decimal(y);

        if (validY.gt(lowBound) && validY.lt(upBound)) return validY;
        else throw new Error('Неподходящее значение параметра X!');
    } catch (error) {
        throw new Error('Неподходящее значение параметра X!');
    }
}

export function validateR(r) {
    for (let i = 0; i < availableR.length; i++) {
        if (r === availableR[i]) return Number(r);
    } throw new Error('Неподходящее значениие параметра R!');
}

