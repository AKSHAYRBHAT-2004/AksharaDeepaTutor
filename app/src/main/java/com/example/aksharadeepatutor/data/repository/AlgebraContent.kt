package com.example.aksharadeepatutor.data.repository

import com.example.aksharadeepatutor.data.model.ChapterContent
import com.example.aksharadeepatutor.data.model.Question

object AlgebraContent {

    private fun q(text: String, o1: String, o2: String, o3: String, o4: String, ans: Int) = 
        Question(text, listOf(o1, o2, o3, o4), ans)

    private val ch1 = listOf(
        q("If 3x - 7 = 14, what is the value of 2x + 5?", "12", "14", "19", "21", 2),
        q("Solve for x: 5(x - 2) = 3x + 8.", "7", "9", "10", "18", 1),
        q("A car rental company charges $30 per day and $0.15 per mile. If John rented a car for 3 days and paid $135, how many miles did he drive?", "150", "300", "450", "600", 1),
        q("Solve the system of equations: 2x + y = 10 and x - y = 2.", "x=4, y=2", "x=3, y=4", "x=2, y=6", "x=6, y=-2", 0),
        q("What is the slope of the line passing through (2, -3) and (-4, 9)?", "-2", "-1/2", "1/2", "2", 0),
        q("Find the x-intercept of the equation 4x - 3y = 24.", "6", "-8", "4", "-6", 0),
        q("If f(x) = 2x^2 - 3x + 1, what is f(-2)?", "3", "11", "15", "-5", 2),
        q("Which of the following is equivalent to (x - 3)(x + 5)?", "x^2 + 2x - 15", "x^2 - 2x - 15", "x^2 + 8x - 15", "x^2 - 8x - 15", 0),
        q("Solve for p: 1/2(p + 4) = 3/4(p - 2).", "14", "-14", "10", "-10", 0),
        q("The sum of three consecutive integers is 126. What is the largest integer?", "41", "42", "43", "44", 2),
        q("If the roots of x^2 - kx + 12 = 0 are 3 and 4, what is k?", "7", "-7", "12", "-12", 0),
        q("Simplify: (2x^3 y^2)^3.", "8x^9 y^6", "6x^6 y^5", "8x^6 y^5", "6x^9 y^6", 0),
        q("Solve the inequality: -3(x - 4) > 15.", "x < -1", "x > -1", "x < 1", "x > 1", 0),
        q("What is the vertex of the parabola y = x^2 - 4x + 3?", "(2, -1)", "(-2, 15)", "(2, 3)", "(4, 3)", 0),
        q("Find the y-intercept of the line parallel to y = 2x + 1 that passes through (3, 10).", "4", "2", "10", "-4", 0),
        q("Solve for a: |2a - 5| = 11.", "a=8 or a=-3", "a=8", "a=-3", "a=3 or a=-8", 0),
        q("If 4^(x+1) = 64, what is x?", "2", "3", "1", "4", 0),
        q("Evaluate log_2(32).", "4", "5", "16", "64", 1),
        q("If a line has a slope of -2/3 and a y-intercept of 4, what is its equation in standard form?", "2x + 3y = 12", "3x + 2y = 12", "2x - 3y = 12", "3x - 2y = 12", 0),
        q("Factor completely: 2x^2 - 18.", "2(x - 3)(x + 3)", "2(x - 9)(x + 9)", "(2x - 6)(x + 3)", "2(x - 3)^2", 0),
        q("Solve for x: sqrt(x + 5) - 2 = 3.", "20", "24", "30", "16", 0),
        q("If the ratio of boys to girls is 3:5 and there are 40 students, how many are girls?", "15", "20", "25", "30", 2),
        q("Which value is not in the domain of f(x) = 1 / (x^2 - 9)?", "0", "3", "9", "-9", 1),
        q("Solve for t: I = Prt.", "t = Pr/I", "t = I/Pr", "t = Ir/P", "t = P/Ir", 1),
        q("If 2x + 3y = 6 and 4x + 6y = 12, how many solutions does the system have?", "Zero", "One", "Two", "Infinite", 3)
    )

    private val ch2 = listOf(
        q("Solve: 2x - 5 < 7", "x < 6", "x > 6", "x < 1", "x > 1", 0),
        q("Solve: -3x >= 12", "x <= -4", "x >= -4", "x <= 4", "x >= 4", 0),
        q("Solve: 5 - 2x > 11", "x < -3", "x > -3", "x < 3", "x > 3", 0),
        q("Solve: 4(x - 2) <= 3x + 5", "x <= 13", "x >= 13", "x <= 7", "x >= 7", 0),
        q("Solve: |x - 4| < 3", "1 < x < 7", "x < 7", "x > 1", "-1 < x < 7", 0),
        q("Solve: |2x + 1| >= 5", "x <= -3 or x >= 2", "-3 <= x <= 2", "x >= 2", "x <= -3", 0),
        q("Solve: x/3 + 4 > 2", "x > -6", "x < -6", "x > 6", "x < 6", 0),
        q("Which inequality represents 'at least 10'?", "x >= 10", "x > 10", "x <= 10", "x < 10", 0),
        q("Solve: -2 < 3x + 4 <= 10", "-2 < x <= 2", "-2 <= x < 2", "2 < x <= 6", "-2 < x <= 6", 0),
        q("Solve: 5x + 3 < 2x - 6", "x < -3", "x > -3", "x < 3", "x > 3", 0),
        q("Solve: 2(x + 3) > 2x + 5", "All real numbers", "No solution", "x > 0", "x < 0", 0),
        q("Solve: 4x - 7 <= 4x - 9", "All real numbers", "No solution", "x <= 0", "x >= 0", 1),
        q("Solve: |x| < -2", "All real numbers", "No solution", "x < -2", "x > 2", 1),
        q("Solve: x^2 - 4 > 0", "x < -2 or x > 2", "-2 < x < 2", "x > 2", "x < -2", 0),
        q("Solve: x^2 - 5x + 6 <= 0", "2 <= x <= 3", "x <= 2 or x >= 3", "x <= -3 or x >= -2", "-3 <= x <= -2", 0),
        q("Solve: (x - 1)(x + 2) > 0", "x < -2 or x > 1", "-2 < x < 1", "x > 1", "x < -2", 0),
        q("Solve: 1/x > 0", "x > 0", "x < 0", "x >= 0", "x <= 0", 0),
        q("Solve: 2/x < 1", "x < 0 or x > 2", "0 < x < 2", "x > 2", "x < 0", 0),
        q("Solve: |3x - 2| <= 4", "-2/3 <= x <= 2", "-2 <= x <= 2/3", "x <= 2", "x >= -2/3", 0),
        q("Solve: -x/2 >= 4", "x <= -8", "x >= -8", "x <= 8", "x >= 8", 0),
        q("Solve: 3x - 1 > 5 or 2x + 3 < 1", "x > 2 or x < -1", "x > 2 and x < -1", "-1 < x < 2", "x < 2 or x > -1", 0),
        q("Solve: 4 < 2x <= 8", "2 < x <= 4", "2 <= x < 4", "4 < x <= 8", "x <= 4", 0),
        q("Which interval is equivalent to x >= 5?", "[5, infinity)", "(5, infinity)", "(-infinity, 5]", "(-infinity, 5)", 0),
        q("Which inequality describes the solid line y = 2x - 1 shaded below?", "y <= 2x - 1", "y < 2x - 1", "y >= 2x - 1", "y > 2x - 1", 0),
        q("Solve: x^3 > 8", "x > 2", "x < 2", "x >= 2", "x <= 2", 0)
    )

    private val ch3 = listOf(
        q("What is a function?", "Every input has exactly one output", "Every output has exactly one input", "A relation with numbers", "A graph", 0),
        q("Which of the following passes the vertical line test?", "y = x^2", "x = y^2", "x^2 + y^2 = 1", "x = 5", 0),
        q("If f(x) = 3x - 4, what is f(2)?", "2", "10", "6", "-2", 0),
        q("If f(x) = x^2 + 1, find f(-3).", "10", "8", "-8", "-10", 0),
        q("What is the domain of f(x) = 1/(x - 2)?", "x != 2", "x > 2", "All real numbers", "x != 0", 0),
        q("What is the range of f(x) = x^2?", "y >= 0", "y > 0", "All real numbers", "y <= 0", 0),
        q("If f(x) = 2x and g(x) = x + 3, what is f(g(x))?", "2x + 6", "2x + 3", "x + 6", "2x^2 + 6x", 0),
        q("If f(x) = x^2 and g(x) = x - 1, what is g(f(3))?", "8", "4", "9", "2", 0),
        q("Find the inverse of f(x) = 2x - 5.", "f^-1(x) = (x + 5)/2", "f^-1(x) = 2x + 5", "f^-1(x) = x/2 - 5", "f^-1(x) = (x - 5)/2", 0),
        q("What is the domain of f(x) = sqrt(x - 3)?", "x >= 3", "x > 3", "x <= 3", "All real numbers", 0),
        q("Is f(x) = x^3 an even or odd function?", "Odd", "Even", "Neither", "Both", 0),
        q("Is f(x) = cos(x) even or odd?", "Even", "Odd", "Neither", "Both", 0),
        q("What is the y-intercept of f(x) = 4x^2 - 3x + 7?", "(0, 7)", "(7, 0)", "(0, -7)", "(0, 0)", 0),
        q("If f(x) = c is a constant function, what is its slope?", "0", "1", "c", "Undefined", 0),
        q("Which of these is a linear function?", "f(x) = 3x + 2", "f(x) = x^2", "f(x) = 1/x", "f(x) = |x|", 0),
        q("If f(x) is shifted up by 3 units, the new equation is:", "f(x) + 3", "f(x + 3)", "f(x) - 3", "f(x - 3)", 0),
        q("If f(x) is shifted right by 2 units, the new equation is:", "f(x - 2)", "f(x + 2)", "f(x) - 2", "f(x) + 2", 0),
        q("Reflecting f(x) across the x-axis gives:", "-f(x)", "f(-x)", "1/f(x)", "|f(x)|", 0),
        q("Which function represents exponential growth?", "f(x) = 2^x", "f(x) = (1/2)^x", "f(x) = x^2", "f(x) = 2x", 0),
        q("What is the asymptote of f(x) = 2^x?", "y = 0", "x = 0", "y = 2", "x = 2", 0),
        q("If f(x) = log(x), what is f(10)?", "1", "0", "10", "Undefined", 0),
        q("What is the domain of f(x) = ln(x)?", "x > 0", "x >= 0", "x != 0", "All real numbers", 0),
        q("If a function is one-to-one, it passes the:", "Horizontal line test", "Vertical line test", "Both", "Neither", 0),
        q("The composition f(f^-1(x)) always equals:", "x", "1", "0", "f(x)", 0),
        q("If f(x) = 3x, find f(x+h) - f(x).", "3h", "3x + 3h", "3", "h", 0)
    )

    private val ch4 = listOf(
        q("What is the degree of the polynomial 4x^3 - 2x^2 + 5?", "3", "4", "2", "1", 0),
        q("Add: (2x^2 + 3x) + (x^2 - 4x).", "3x^2 - x", "3x^2 + 7x", "x^2 - x", "2x^4 - 12x^2", 0),
        q("Subtract: (5x^2 - 2) - (3x^2 + 4).", "2x^2 - 6", "2x^2 + 2", "8x^2 + 2", "8x^2 - 6", 0),
        q("Multiply: 2x(x^2 - 3x + 1).", "2x^3 - 6x^2 + 2x", "2x^3 - 3x + 1", "2x^2 - 6x + 2", "2x^3 - 6x^2 + 1", 0),
        q("Expand: (x + 4)(x - 3).", "x^2 + x - 12", "x^2 - x - 12", "x^2 + 7x - 12", "x^2 - 12", 0),
        q("Expand: (2x - 1)(3x + 2).", "6x^2 + x - 2", "6x^2 - x - 2", "6x^2 + 7x - 2", "6x^2 - 2", 0),
        q("Expand: (x + 5)^2.", "x^2 + 10x + 25", "x^2 + 25", "x^2 + 5x + 25", "x^2 + 10x + 10", 0),
        q("Expand: (x - 4)^2.", "x^2 - 8x + 16", "x^2 - 16", "x^2 - 4x + 16", "x^2 + 8x + 16", 0),
        q("Factor: x^2 - 9.", "(x - 3)(x + 3)", "(x - 9)(x + 1)", "(x - 3)^2", "(x + 3)^2", 0),
        q("Factor: 4x^2 - 25.", "(2x - 5)(2x + 5)", "(4x - 5)(x + 5)", "(2x - 5)^2", "2(x - 5)(x + 5)", 0),
        q("Factor: x^2 + 6x + 8.", "(x + 2)(x + 4)", "(x + 6)(x + 2)", "(x + 8)(x + 1)", "(x - 2)(x - 4)", 0),
        q("Factor: x^2 - 5x + 6.", "(x - 2)(x - 3)", "(x - 6)(x + 1)", "(x + 2)(x + 3)", "(x - 5)(x + 1)", 0),
        q("Factor: 2x^2 + 7x + 3.", "(2x + 1)(x + 3)", "(2x + 3)(x + 1)", "(2x + 1)(x + 1)", "(2x + 3)(x + 3)", 0),
        q("Factor out the GCF: 6x^3 - 9x^2.", "3x^2(2x - 3)", "3x(2x^2 - 3x)", "x^2(6x - 9)", "3(2x^3 - 3x^2)", 0),
        q("Divide (x^2 + 5x + 6) by (x + 2).", "x + 3", "x + 2", "x + 4", "x + 6", 0),
        q("Use synthetic division to divide (x^3 - 2x^2 + 4) by (x - 1). What is the remainder?", "3", "1", "0", "4", 0),
        q("By the Remainder Theorem, if f(x) is divided by (x - a), the remainder is:", "f(a)", "f(-a)", "a", "-a", 0),
        q("Is (x - 2) a factor of x^3 - 8?", "Yes", "No", "Only if x=0", "Cannot be determined", 0),
        q("Factor: x^3 - 27.", "(x - 3)(x^2 + 3x + 9)", "(x - 3)(x^2 - 3x + 9)", "(x - 3)^3", "(x + 3)(x^2 - 3x + 9)", 0),
        q("Factor: x^3 + 8.", "(x + 2)(x^2 - 2x + 4)", "(x + 2)(x^2 + 2x + 4)", "(x + 2)^3", "(x - 2)(x^2 + 2x + 4)", 0),
        q("Find the roots of x(x - 4)(x + 5) = 0.", "0, 4, -5", "4, -5", "0, -4, 5", "1, 4, -5", 0),
        q("What is the maximum number of real roots for a polynomial of degree 4?", "4", "3", "5", "Infinite", 0),
        q("According to the Fundamental Theorem of Algebra, a polynomial of degree n has exactly ___ complex roots.", "n", "n-1", "n+1", "2n", 0),
        q("Which of the following is a binomial?", "3x + 2", "4x^2", "x^2 + x + 1", "5", 0),
        q("If the leading coefficient is negative and degree is even, the end behavior is:", "Down/Down", "Up/Up", "Down/Up", "Up/Down", 0)
    )

    private val ch5 = listOf(
        q("What is the standard form of a quadratic equation?", "ax^2 + bx + c = 0", "y = mx + b", "a(x-h)^2 + k", "x^2 + y^2 = r^2", 0),
        q("What is the shape of the graph of a quadratic function?", "Parabola", "Line", "Circle", "Hyperbola", 0),
        q("Solve x^2 = 25.", "x = 5, -5", "x = 5", "x = -5", "x = 25", 0),
        q("Solve (x - 3)^2 = 16.", "x = 7, -1", "x = 4, -4", "x = 19, -13", "x = 7", 0),
        q("What is the quadratic formula?", "x = (-b +/- sqrt(b^2 - 4ac)) / 2a", "x = (b +/- sqrt(b^2 + 4ac)) / 2a", "x = (-b +/- sqrt(b^2 - 4ac)) / a", "x = -b / 2a", 0),
        q("Find the discriminant of 2x^2 - 5x + 3 = 0.", "1", "25", "-1", "49", 0),
        q("If the discriminant is positive, how many real solutions are there?", "2", "1", "0", "Infinite", 0),
        q("If the discriminant is zero, how many real solutions are there?", "1", "2", "0", "Infinite", 0),
        q("If the discriminant is negative, how many real solutions are there?", "0", "1", "2", "Infinite", 0),
        q("Solve x^2 - 4x - 5 = 0 by factoring.", "x = 5, -1", "x = -5, 1", "x = 5, 1", "x = -5, -1", 0),
        q("What is the vertex of y = (x - 2)^2 + 4?", "(2, 4)", "(-2, 4)", "(2, -4)", "(-2, -4)", 0),
        q("What is the axis of symmetry for y = 3x^2 - 12x + 1?", "x = 2", "x = -2", "x = 4", "x = -4", 0),
        q("Does y = -x^2 + 4x - 1 open up or down?", "Down", "Up", "Neither", "Both", 0),
        q("What is the y-intercept of y = 2x^2 + 3x - 5?", "-5", "2", "3", "0", 0),
        q("Find the roots of x^2 + 9 = 0.", "x = 3i, -3i", "x = 3, -3", "x = 9, -9", "No solution", 0),
        q("Complete the square for x^2 + 6x. What number must be added?", "9", "36", "3", "12", 0),
        q("Complete the square for x^2 - 10x.", "25", "-25", "100", "-50", 0),
        q("Write y = x^2 - 4x + 1 in vertex form.", "y = (x - 2)^2 - 3", "y = (x - 2)^2 + 1", "y = (x + 2)^2 - 3", "y = (x - 4)^2 + 1", 0),
        q("A ball is thrown up with equation h(t) = -16t^2 + 32t. When does it hit the ground?", "t = 2", "t = 0", "t = 1", "t = 4", 0),
        q("What is the maximum height of h(t) = -16t^2 + 32t?", "16", "32", "64", "8", 0),
        q("Solve x^2 - x - 12 = 0.", "x = 4, -3", "x = -4, 3", "x = 6, -2", "x = 12, -1", 0),
        q("If the roots of a quadratic are 2 and 5, what is the equation?", "x^2 - 7x + 10 = 0", "x^2 + 7x + 10 = 0", "x^2 - 3x - 10 = 0", "x^2 + 3x - 10 = 0", 0),
        q("What is the sum of the roots of 3x^2 - 12x + 7 = 0?", "4", "-4", "12", "7/3", 0),
        q("What is the product of the roots of 2x^2 - 5x + 8 = 0?", "4", "8", "-5/2", "5/2", 0),
        q("Solve 2x^2 = 18.", "x = 3, -3", "x = 9, -9", "x = 3", "x = 9", 0)
    )

    val chapters = listOf(
        ChapterContent(1, "Linear Equations", "https://www.youtube.com/watch?v=MelAhOepMrg", ch1),
        ChapterContent(2, "Inequalities", "https://www.youtube.com/watch?v=xOxvyeSl0uA", ch2),
        ChapterContent(3, "Functions", "https://www.youtube.com/watch?v=kvGsIo1TmsM", ch3),
        ChapterContent(4, "Polynomials", "https://www.youtube.com/watch?v=Vm7H0VTlIco", ch4),
        ChapterContent(5, "Quadratic Equations", "https://www.youtube.com/watch?v=IlNAJl36-10", ch5)
    )
}
