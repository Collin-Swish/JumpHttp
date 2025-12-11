file = open("media-types.txt", "r")

for i in file:
    key, val = i.split(" ")
    print(f'case "{key}":')
    print(f'    return "{val[:-1]}";')

file.close()