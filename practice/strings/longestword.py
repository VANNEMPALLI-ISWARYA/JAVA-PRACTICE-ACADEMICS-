def longword(s):
    words=s.split()
    longest=max(words,key=len)
    return longest
str=input("Enter a string:")
result=longword(str)
print(f"the longest word:{result}")
