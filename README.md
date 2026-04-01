# ray-casting-point-locator
# Point in Polygon Classification

## 1. Requirement

The objective is to classify the position of a point **M(x_M, y_M)** relative to a simple polygon defined by its vertices **A₁, A₂, ..., Aₙ**.

The program determines whether point **M** is located:
* **Inside** the polygon
* **Outside** the polygon
* **On the Boundary** (on one of the edges or coinciding with a vertex)

### Methodology: Ray Casting Algorithm
To determine the position, the **Ray Casting Algorithm** is used. A horizontal ray is projected from point **M** towards infinity. 
* If the number of intersections with the polygon edges is **odd**, the point is **Inside**.
* If the number of intersections is **even**, the point is **Outside**.
* **Boundary Check:** Before applying ray casting, the algorithm explicitly checks if the point lies directly on an edge or vertex to ensure accuracy for boundary cases.

---

## 2. Practical Example

### Polygon Vertices
The polygon is defined by the following Cartesian coordinates (x, y):
`(-10, 8), (-1, 18), (5, 8), (9, 15), (13, 8), (17, 16), (19, -3), (-5, -5), (9, 2), (-1, 9)`

### Test Cases and Results

| Point M (x, y) | Method / Observation | Result |
| :--- | :--- | :--- |
| **(0, 9)** | Ray Casting: 5 intersections (Odd) | **Inside** (M ∈ Polygon) |
| **(12, 7)** | Ray Casting: 1 intersection (Odd) | **Inside** (M ∈ Polygon) |
| **(9, 1)** | Ray Casting: 2 intersections (Even) | **Outside** (M ∉ Polygon) |
| **(-5, -5)** | Point coincides with a vertex | **Boundary** (M ∈ Boundary) |
