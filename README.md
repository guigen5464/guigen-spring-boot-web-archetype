# README

## Usage

To generate a new project from this archetype, type:

### bash
rm -rf spring-boot-archetype-example
mvn archetype:generate \
    -DinteractiveMode=false \
    -DarchetypeGroupId=work.guigen.archetype \
    -DarchetypeArtifactId=guigen-spring-boot-web-archetype \
    -DarchetypeVersion=1.0.6  \
    -DgroupId=work.guigen.example  \
    -DartifactId=spring-boot-archetype-example  \
    -Dversion=1.0-SNAPSHOT

### idea（演示）

archetype:

    work.guigen.archetype:guigen-spring-boot-web-archetype

version:

    1.0.6

### windows terminal(powershell好像有问题)


## Develop

#### References

+ https://packages.aliyun.com/repos/2182069-release-WahyBy/guide

## References

+ [maven-archetype-archetype](https://maven.apache.org/archetypes/maven-archetype-archetype/index.html)
+ [maven-archetype-plugin](https://maven.apache.org/archetype/maven-archetype-plugin/index.html)
+ [maven-assembly-configuration-file](https://maven.apache.org/components/plugins-archives/maven-assembly-plugin-LATEST/assembly-component.html)
+ 官方项目（参考了一些地方，比如archetype-metadata.xml文件
  + https://github.com/apache/maven-archetype