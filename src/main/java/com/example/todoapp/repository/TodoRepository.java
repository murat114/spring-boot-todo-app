package com.example.todoapp.repository;

import com.example.todoapp.entity.Todo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
// Importiert JpaRepository.
//
// JpaRepository gehört zu Spring Data JPA.
//
// Diese Schnittstelle liefert automatisch
// viele fertige Datenbankmethoden:
//
// - save()
// - findAll()
// - findById()
// - delete()
// usw.
//
// Dadurch muss man viele SQL Queries
// nicht selbst schreiben.
// Bedeutung:
// -> zuständig für Datenbankzugriffe
//
// Spring erkennt dadurch automatisch,
// dass dies ein Bean im Spring Container ist.
//
// Außerdem hilft es bei Exception Handling
// von Datenbankfehlern.
@Repository
// interface bedeutet:
//
// Hier wird keine konkrete Implementierung geschrieben.
//
// Spring erstellt die Implementierung
// automatisch zur Laufzeit.
//
// extends JpaRepository<Todo, Long>
//
// Todo:
// -> mit welcher Entity gearbeitet wird
//
// Long:
// -> Datentyp der ID
public interface TodoRepository extends JpaRepository<Todo, Long> {

    List<Todo> findByCompleted(boolean completed);

    long countByCompleted(boolean completed);
}