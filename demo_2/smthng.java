#include <iostream>
using namespace std;

class Complex
{
    float real, imag;

public:
    void input()
    {
        cin >> real >> imag;
    }

    Complex operator + (Complex c)
    {
        Complex temp;
        temp.real = real + c.real;
        temp.imag = imag + c.imag;
        return temp;
    }

    void display()
    {
        cout << real << " + " << imag << "i";
    }
};

int main()
{
    Complex c1, c2, c3;

    c1.input();
    c2.input();

    c3 = c1 + c2;

    c3.display();

    return 0;
}