def remove(s):
    return "".join(dict.fromkeys(s))
str=input("Enter a string:")
result=remove(str)
print(f"string without duplicates:{result}")
