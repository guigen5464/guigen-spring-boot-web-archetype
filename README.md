# README

## Usage

To generate a new project from this archetype, type:

### bash
rm -rf spring-boot-archetype-example
mvn archetype:generate \
    -DinteractiveMode=false \
    -DarchetypeGroupId=work.guigen.archetype \
    -DarchetypeArtifactId=guigen-spring-boot-web-archetype \
    -DarchetypeVersion=1.0.4  \
    -DgroupId=work.guigen.example  \
    -DartifactId=spring-boot-archetype-example  \
    -Dversion=1.0-SNAPSHOT

### windows terminal(powershell好像有问题)


## Develop

### Install the plugin locally

    mvn clean install

### Deploy the lib to the remote repository

    mvn clean deploy

#### References

+ https://packages.aliyun.com/repos/2182069-release-WahyBy/guide

## References

[maven-archetype-archetype](https://maven.apache.org/archetypes/maven-archetype-archetype/index.html)
[maven-archetype-plugin](https://maven.apache.org/archetype/maven-archetype-plugin/index.html)
[maven-assembly-configuration-file](https://maven.apache.org/components/plugins-archives/maven-assembly-plugin-LATEST/assembly-component.html)

### Reference Instructions

#### maven-archetype-archetype

The maven-archetype-archetype generates this project, 
and this project will generate an archetype-project 
which will generate a spring-boot project. 

In another word,
maven-archetype-archetype generates archetype-project,
and archetype-project generates application project.

#### maven-archetype-plugin

Help you how to write the files in the `archetype-resources` and `META-INF.maven`

