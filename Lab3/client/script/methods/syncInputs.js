import { STATE } from "../state/state.js";

export function syncInputs() {

    const inputX = document.getElementById('SelectParametrX');
    const inputY = document.getElementById('parametrY');
    const inputR = document.getElementById(`${STATE.parametrR}R`);

    inputX.value = STATE.parametrX.toString();
    if (!inputX.value) {
        inputX.value = '1';
    }

    inputY.value = STATE.parametrY.toString();
    const y = Number(inputY.value);
    if (!Number.isFinite(y) || y < -3 || y > 5) {
        inputY.value = '1';
    }

    inputR.checked = true;
}