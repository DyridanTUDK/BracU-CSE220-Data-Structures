import turtle,random
t = turtle.Turtle()
t.speed(0)
turtle.bgcolor("black")

turtle.colormode(255)

for i in range(100):
    t.penup()
    t.goto(random.randint(-200,200), random.randint(-200,200))
    t.pendown()
    sides = random.choice([3,4,5,6,8])
    color = (random.randint(50,255), random.randint(50,255), random.randint(50,255))
    t.pencolor(color)
    size = random.choice([10,25,30,35,40,45,])
    for j in range(sides):
        t.forward(size)
        t.right(145)

turtle.done()