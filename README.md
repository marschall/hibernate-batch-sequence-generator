Hibernate Batch Sequence Generator [![Build Status](https://github.com/marschall/hibernate-batch-sequence-generator/actions/workflows/maven.yml/badge.svg?branch=v3)](https://github.com/marschall/hibernate-batch-sequence-generator/actions?query=branch%3Av3) [![Maven Central](https://img.shields.io/maven-central/v/com.github.marschall/hibernate-batch-sequence-generator?color=31c653&label=maven%20central)](https://central.sonatype.com/artifact/com.github.marschall/hibernate-batch-sequence-generator)  [![Javadocs](https://www.javadoc.io/badge/com.github.marschall/hibernate-batch-sequence-generator.svg)](https://www.javadoc.io/doc/com.github.marschall/hibernate-batch-sequence-generator)  [![OpenSSF Scorecard](https://api.scorecard.dev/projects/github.com/marschall/hibernate-batch-sequence-generator/badge)](https://scorecard.dev/viewer/?uri=github.com/marschall/hibernate-batch-sequence-generator) 
==================================

A batch sequence generator for Hibernate that uses [recursive queries](https://en.wikipedia.org/wiki/Hierarchical_and_recursive_queries_in_SQL) to preallocate multiple values in a single database access.

The code is also present in [Hibernate Types](https://github.com/vladmihalcea/hibernate-types) starting with version 2.13.1.

```xml
<dependency>
  <groupId>com.github.marschall</groupId>
  <artifactId>hibernate-batch-sequence-generator</artifactId>
  <version>3.2.2</version>
</dependency>
```

- Versions 3.2.x support Hibernate 7.4.
- Versions 3.0.x support Hibernate 7.3.
- Versions 2.3.x support Hibernate 6.6.
- Versions 2.2.x support Hibernate 6.5.
- Versions 2.1.x support Hibernate 6.4.
- Versions 2.0.x support Hibernate 6.x.
- Versions 1.x support Hibernate 5.6.

This sequence generator combines the advantages of several existing sequence generators and avoids their disadvantages:

- [hi/lo](https://vladmihalcea.com/2014/06/23/the-hilo-algorithm/)
  - all database access has to be aware of it
  - there is no clear relationship between the current sequence value and the column value
- `pooled` and `pooledlo`
  - `INCREMENT BY` has to be set on the database sequence
  - direct use of the sequence can cause a lot of identifier waste
  - the pool size and the `INCREMENT BY` value need to match
- `IDENTITY`
  - does not support JDBC batch inserts
- `TABLE`
  - has bad write performance

The limitations of this sequence generator are:

- limited database dialect support (see below)
- if you're using hbm2ddl then the `CACHE` value on the sequence is not set

Usage
-----

You can use this sequence generator like this

```java
@Id
@BatchSequence(name = "SOME_SEQUENCE_NAME", fetch_size = SOME_FETCH_SIZE_VALUE)
private Long someColumnName;
```

You need to configure the following things

<dl>
<dt>SOME_SEQUENCE_NAME</dt>
<dd>The logical name of the sequence from which the values should be fetched. Optional, can be dervied using `ImplicitDatabaseObjectNamingStrategy` / `hibernate.id.db_structure_naming_strategy`</dd>
<dt>SOME_FETCH_SIZE_VALUE</dt>
<dd>integer, how many values should be fetched at once, this should be equal to the <code>CACHE</code> value of the sequence, optional, default value is 10</dd>
</dl>


Database Support
----------------

The following RDBMS have been verified to work

- DB2
- Firebird
- H2
- HSQLDB
- MariaDB 10.3 with Hibernate 5.2.17 or later
- Oracle
- Postgres
- SQL Sever
- In theory any RDBMS that supports `WITH RECURSIVE` and sequences is supported.

Unfortunately these RDBMS are currently not supported

- MySQL due to the lack of sequence support

DDL
---

For the best possible performance the `CACHE` value of the database sequence should be set to the same value as the `"fetch_size"` parameter.

Hibernate Versions
------------------

The project has been developed and tested against Hibernate 6.5.

Dependencies
------------

The project has no dependencies other than Hibernate.

Further Reading
---------------

- https://vladmihalcea.com/hibernate-batch-sequence-generator/
- https://vladmihalcea.com/how-to-batch-insert-and-update-statements-with-hibernate/
- https://docs.jboss.org/hibernate/orm/5.0/manual/en-US/html/ch03.html#configuration-optional-properties
- https://vladmihalcea.com/hibernate-identity-sequence-and-table-sequence-generator/
- https://dzone.com/articles/how-batch-insert-and-update
