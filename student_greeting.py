VERSION = '1.1.0'

def main():
    print("Student Greeting v" + VERSION)
    name = input("What is your name? ")
    print(f"Hello {name}")
    age = int(input("How old are you? "))
    print(f"In 10 years you will be {age + 10} years old.")                  

if __name__ == "__main__":
    main()
