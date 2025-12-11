import json

file = open("status_codes.json", "r")

codes = json.loads(file.read())

for num in codes:
    print(f'    {codes[num]["message"].replace(" ", "")}({num},"{codes[num]["message"]}"),')


file.close()