# Java grid-model coursework archive

This archive records a second-semester Java programming project at Amirkabir University of Technology. The published files include a standalone grid reader and two original model types. The grid reader extracts the text-parsing work from the original local map reader and operates on a synthetic fixture.

## Run the sample

Use a recent JDK. In PowerShell, from the repository root:

~~~powershell
javac -d build src/model/TileGridReader.java src/model/Speed.java src/model/Target.java
java -cp build Model.TileGridReader examples/sample-grid.txt 3 4
~~~

~~~text
A A B B
A C C B
D D C B
~~~

The parser requires the requested number of whitespace-separated cells. It rejects extra or missing cells and dimensions of zero or less.

## What the public archive contains

The original assignment used JavaFX, local state and a grid-based game loop. This public study extract omits the full game, its character and level data, images, sounds, UI resources, screenshots, compiled outputs and profile data. The extract runs independently of JavaFX and commercial game content.
