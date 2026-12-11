const colors = {
    R: '#e06666ff',
    B: '#6fa8dcff',
    G: '#93c47dff',
    W: '#ffffff'
}
let labelsOn = false
const faceToFrontTransforms = [
    'rotateY(0deg)',    // front
    'rotateY(180deg)',  // back
    'rotateY(-90deg)',  // right
    'rotateY(90deg)',   // left
    'rotateX(-90deg)',  // top
    'rotateX(90deg)'    // bottom
]

function enableHorizontalDragging(container) {
    let activePointerId = null
    let lastX = 0
    let rotationY = 0

    container.addEventListener('pointerdown', event => {
        if (!event.isPrimary || (event.pointerType === 'mouse' && event.button !== 0)) return

        activePointerId = event.pointerId
        lastX = event.clientX
        container.setPointerCapture(event.pointerId)
        container.classList.add('is-dragging')
    })

    container.addEventListener('pointermove', event => {
        if (event.pointerId !== activePointerId) return

        rotationY += (event.clientX - lastX) * 0.5
        lastX = event.clientX
        container.style.transform = `rotateY(${rotationY}deg)`
    })

    const stopDragging = event => {
        if (event.pointerId !== activePointerId) return

        activePointerId = null
        container.classList.remove('is-dragging')
    }

    container.addEventListener('pointerup', stopDragging)
    container.addEventListener('pointercancel', stopDragging)
}

window.addEventListener('DOMContentLoaded', () => {
    const container = document.querySelector('.cube-container')
    if (!container) {
        throw new Error('Cube container was not found.')
    }
    enableHorizontalDragging(container)

    const labelButton = document.getElementById('labelBtn')
    labelButton.addEventListener('click', changeLabels)

    function changeLabels() {
        labelsOn = !labelsOn
        container.classList.toggle('labels-hidden', !labelsOn)
        labelButton.textContent = `LABELS: ${labelsOn ? 'OFF' : 'ON'}`
    }

    document.getElementById('restartBtn').addEventListener('click', () => {
        window.location.href = 'input.html'
    })

    const rawFaces = sessionStorage.getItem('sharedData')
    const rawSolution = sessionStorage.getItem('sharedOutput')
    if (!rawFaces || !rawSolution) {
        console.error('Missing cube faces or orientation solution in session storage.')
        return
    }

    const allFaces = JSON.parse(rawFaces)
    const cubes = document.querySelectorAll('.cube-container .cube')

    if (!Array.isArray(allFaces) || allFaces.length !== cubes.length) {
        throw new Error('Expected face data for each of the four cubes.')
    }

    cubes.forEach((cube, cubeIndex) => {
        const cubeFaces = cube.querySelectorAll('.face')
        if (!Array.isArray(allFaces[cubeIndex]) || allFaces[cubeIndex].length !== cubeFaces.length) {
            throw new Error(`Invalid face data for cube ${cubeIndex + 1}.`)
        }

        cubeFaces.forEach((face, faceIndex) => {
            const color = colors[allFaces[cubeIndex][faceIndex]]
            if (!color) {
                throw new Error(`Invalid color for cube ${cubeIndex + 1}, face ${faceIndex + 1}.`)
            }
            face.style.backgroundColor = color
        })
    })

    const solutionStatus = document.getElementById('solutionStatus')
    if (rawSolution.trim().toLowerCase() === 'no solution') {
        solutionStatus.textContent = 'No solution for inputted cubes. Here is the original orientation of the cubes.'
        cubes.forEach(cube => {
            cube.style.transform = ''
        })
        sessionStorage.removeItem('sharedData')
        sessionStorage.removeItem('sharedOutput')
        return
    } else {
        solutionStatus.textContent = 'Solution found! Here is the orientation of the cubes.'
    }

    const solution = JSON.parse(rawSolution)
    console.log(rawSolution)
    console.log(solution)
    if (!Array.isArray(solution) || solution.length !== cubes.length) {
        throw new Error('Expected orientation data for each of the four cubes.')
    }

    cubes.forEach((cube, cubeIndex) => {
        if (!Array.isArray(solution[cubeIndex]) || solution[cubeIndex].length !== 2) {
            throw new Error(`Invalid orientation data for cube ${cubeIndex + 1}.`)
        }
        const [frontFace, rotation] = solution[cubeIndex]
        if (!Number.isInteger(frontFace) || frontFace < 0 || frontFace > 5 ||
            ![0, 90, 180, 270].includes(rotation)) {
            throw new Error(`Invalid orientation data for cube ${cubeIndex + 1}.`)
        }

        cube.style.transform = `rotateX(-25deg) rotateY(35deg) rotateZ(${rotation}deg) ${faceToFrontTransforms[frontFace]}`
    })

    sessionStorage.removeItem('sharedData')
    sessionStorage.removeItem('sharedOutput')
})


