const colors = ['#e06666ff', '#6fa8dcff', '#93c47dff', '#ffffff']
var labelsOn = true
const resetCubeRotations = []

document.querySelectorAll('.cube-container').forEach(container => {
    const scene = container.querySelector('.scene')
    const cube = container.querySelector('.cube')
    const faces = container.querySelectorAll('.face')

    faces.forEach(face => {
        face.style.backgroundColor = colors[0]
    })

    let isDragging = false
    let hasMoved = false
    let startX = 0
    let startY = 0
    let currentX = -25
    let currentY = 35
    let activePointerId = null

    resetCubeRotations.push(() => {
        isDragging = false
        hasMoved = false
        activePointerId = null
        currentX = -25
        currentY = 35
        cube.style.transform = `rotateX(${currentX}deg) rotateY(${currentY}deg)`
    })

    scene.addEventListener('pointerdown', event => {
        isDragging = true
        hasMoved = false
        activePointerId = event.pointerId
        startX = event.clientX
        startY = event.clientY
    })

    window.addEventListener('pointermove', event => {
        if (!isDragging || event.pointerId !== activePointerId) return

        const deltaX = event.clientX - startX
        const deltaY = event.clientY - startY

        if (Math.abs(deltaX) > 5 || Math.abs(deltaY) > 5) {
            hasMoved = true
        }

        currentY += deltaX * 0.5
        currentX -= deltaY * 0.5
        cube.style.transform = `rotateX(${currentX}deg) rotateY(${currentY}deg)`

        startX = event.clientX
        startY = event.clientY
    })

    const stopDragging = event => {
        if (event.pointerId !== activePointerId) return
        isDragging = false
        activePointerId = null
    }

    window.addEventListener('pointerup', stopDragging)
    window.addEventListener('pointercancel', stopDragging)

    faces.forEach(face => {
        face.addEventListener('click', () => {
            if (hasMoved) return

            let index = parseInt(face.getAttribute('data-color-index'), 10)
            index = (index + 1) % colors.length
            face.setAttribute('data-color-index', index)
            face.style.backgroundColor = colors[index]
        })
    })
})

const labelButton = document.getElementById("labelBtn")
labelButton.textContent = 'LABELS: OFF'
labelButton.addEventListener('click', changeLabels)

function changeLabels() {
    labelsOn = !labelsOn
    document.querySelector('.all-cubes').classList.toggle('labels-hidden', !labelsOn)
    labelButton.textContent = `LABELS: ${labelsOn ? 'OFF' : 'ON'}`
}

const repoBtn = document.getElementById("repositionBtn")
repoBtn.addEventListener('click', resetCubesPosition)
function resetCubesPosition() {
    resetCubeRotations.forEach(resetRotation => resetRotation())
}

document.getElementById("submitBtn").onclick = callJavaFunction

async function callJavaFunction() {
    var allFaces = [
        ['X', 'X', 'X', 'X', 'X', 'X'],
        ['X', 'X', 'X', 'X', 'X', 'X'],
        ['X', 'X', 'X', 'X', 'X', 'X'],
        ['X', 'X', 'X', 'X', 'X', 'X']
    ]
    const faces = document.querySelectorAll('.cube-container .face')
    faces.forEach((face, index) => {
        const row = Math.floor(index / 6)
        const col = index % 6
        if (row >= 4) return
        bgColor = window.getComputedStyle(face).backgroundColor
        if (bgColor.includes('(224, 102, 102)')) {
            allFaces[row][col] = 'R'
        }
        else if (bgColor.includes('(111, 168, 220)')) {
            allFaces[row][col] = 'B'
        }
        else if (bgColor.includes('(147, 196, 125)')) {
            allFaces[row][col] = 'G'
        }
        else if (bgColor.includes('(255, 255, 255)')) {
            allFaces[row][col] = 'W'
        }
        else {
            allFaces[row][col] = 'Z'
        }
    })

    var output = ""
    input = allFaces
    console.log(allFaces)
    try {
        const response = await fetch(`http://localhost:8080/api/solve?data=${encodeURIComponent(input)}`)
        const result = await response.text()
        if (response.status === 422) {
            output = result
        } else if (!response.ok) {
            output = `Java server error (${response.status}): ${result}`
        } else {
            output = result
        }
    } catch (err) {
        output = "Failed to connect to Java: " + err.message
    }

    console.log(output)

    sessionStorage.setItem('sharedData', JSON.stringify(allFaces))
    sessionStorage.setItem('sharedOutput', output)
    window.location.href = 'output.html'

}

