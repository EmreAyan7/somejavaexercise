class Student:
    def __init__(self):
        self.name = ""
        self.age = 0

    def printInfo(self):
        print(self.name, "-", self.age)


s1 = Student()
s1.name = "EMRE"
s1.age = 21

s2 = Student()
s2.name = "yigit"
s2.age = 21

s1.printInfo()
s2.printInfo()