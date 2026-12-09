# Project 6 - CharacterExplorer (Part 2: RecyclerView Edition)

Submitted by: **Brandon Vargas**

**CharacterExplorer** is an Android application that uses the Rick and Morty API to display a vertically scrollable list of characters in a RecyclerView using the CodePath AsyncHTTPClient library.

Time spent: **10** hours spent in total.

## Application Features

The following **required** functionality is completed:

- [x] **API Integration**: Makes an API call using AsyncHTTPClient to fetch a list of character entries from the Rick and Morty API (`https://rickandmortyapi.com/api/character?page=1`).
- [x] **RecyclerView Implementation**: Implements a RecyclerView to display a list of API entries.
- [x] **Data Display**: Every row in the RecyclerView displays at least three pieces of data for each item (character image, name, species, and status).
- [x] **Vertical Scrolling**: Users can scroll vertically through the list of characters, with repeated character cards continuing beyond the visible screen.

The following **optional** features are unimplemented:
- [ ] Additional filtering or search functionality.
- [ ] Pull-to-refresh or infinite scrolling.

## Walkthrough Video

<div align="center">
  <a href="https://imgur.com/a/4xkIHvd">
    <img src="https://imgur.com/a/4xkIHvd" alt="Video Walkthrough" width="300" />
  </a>
</div>

[Walkthrough Video Link](https://imgur.com/a/4xkIHvd)

## API Choice

- **Chosen API**: Rick and Morty API ([Documentation](https://rickandmortyapi.com/documentation))
- **Endpoint Used**: `https://rickandmortyapi.com/api/character?page=1`
- **Data Retrieved**: Character list containing name (`name`), species (`species`), status (`status`), and avatar image (`image`).

## Notes

Transitioning from a single-item view to a RecyclerView displaying multiple character entries retrieved from the Rick and Morty API page endpoint (`page=1`) with Picasso image loading and custom ViewHolder/Adapter implementation.

## License

Copyright [2026] [Brandon Vargas]

Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
