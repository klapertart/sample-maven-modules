# Belajar Apache Maven - Multi Module Project

Contoh project Java sederhana yang mendemonstrasikan penggunaan **Maven Multi-Module**.

## Struktur Project

```
sample-maven-modules/
├── pom.xml                        # Parent POM
├── belajar-apache-maven-app/      # Modul aplikasi utama
└── belajar-apache-maven-data/     # Modul data / model
```

## Modul

| Modul | Deskripsi |
|-------|-----------|
| `belajar-apache-maven-app` | Modul utama yang berisi logika aplikasi |
| `belajar-apache-maven-data` | Modul data yang digunakan sebagai dependensi oleh modul app |

## Teknologi

- **Java** 1.8
- **Apache Maven** (Multi-Module)
- **JUnit** 4.11 (testing)
- **Gson** 2.10 (JSON processing)

## Cara Menjalankan

### Prasyarat

- Java 8 atau lebih baru
- Apache Maven terinstal

### Build semua modul

```bash
mvn clean install
```

### Build dan package dengan dependencies

```bash
mvn clean package
```

File JAR hasil build akan tersedia di `belajar-apache-maven-app/target/`.

### Menjalankan aplikasi

```bash
java -jar belajar-apache-maven-app/target/belajar-apache-maven-app-1.0-SNAPSHOT-jar-with-dependencies.jar
```

## Informasi Project

- **Group ID:** `klapertart-lab`
- **Artifact ID:** `belajar-apache-maven`
- **Version:** `1.0-SNAPSHOT`
- **Main Class:** `klapertart.lab.maven.App`

## Referensi

- [Apache Maven Documentation](https://maven.apache.org/guides/)
- [Maven Multi-Module Projects](https://maven.apache.org/guides/mini/guide-multiple-modules.html)
