from bs4 import BeautifulSoup
import requests

URL = "https://developer.mozilla.org/en-US/docs/Web/HTTP/Guides/MIME_types/Common_types"
res = requests.get(URL)

html_content = res.text

soup = BeautifulSoup(html_content, "html.parser")

table = soup.find("table")

for row in table.find_all("tr"):
    cols = row.find_all('td')
    if len(cols) == 0:
        continue
    ext, _, mimetype = [col.get_text(strip=True) for col in cols]
    print(ext, mimetype)