del ..\spring-boot-archetype-example /q

mvn archetype:generate \
    -DinteractiveMode=false \
    -DarchetypeGroupId=work.guigen.archetype \
    -DarchetypeArtifactId=guigen-spring-boot-web-archetype \
    -DarchetypeVersion=1.0.4  \
    -DgroupId=work.guigen.example  \
    -DartifactId=spring-boot-archetype-example  \
    -Dversion=1.0-SNAPSHOT \
    -outputDirectory=..\
