def occur(s,char):
    return s.count(char)
str=input("Enter a string:")
chr=input("char:")
ocur=occur(str,chr)
print(f"the {chr} is occured in the given string '{str}' is {ocur} times")
    
