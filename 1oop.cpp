#include <iostream>
using namespace std;

class Student {
public:
    string name;
    int age;

    Student() {
        name = "";
        age = 0;
    }

    void printInfo() {
        cout << name << " - " << age << endl;
    }
};

int main() {
    Student s1;
    s1.name = "EMRE";
    s1.age = 21;

    Student s2;
    s2.name = "yigit";
    s2.age = 21;

    s1.printInfo();
    s2.printInfo();

    return 0;
}