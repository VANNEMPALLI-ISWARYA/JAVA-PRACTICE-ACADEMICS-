def vowelandconstant(s):
    vowels="aeioAEIOU"
    vowel_count=0
    const_count=0
    for char in s:
        if char.isalpha():
            if char in vowels:
                vowel_count+=1
            else:
                const_count+=1
    return vowel_count,const_count
str=input("Enter:")
vowel,constant=vowelandconstant(str)
print(f"vowels:{vowel}")
print(f"constants:{constant}")
