def palindrome(s):
    return s==s[::-1]
str=input("Enter a string:")
if palindrome(str):
    print(f"{str} is a palindrome")
else:
    print(f"{str} is not a palindrome")
