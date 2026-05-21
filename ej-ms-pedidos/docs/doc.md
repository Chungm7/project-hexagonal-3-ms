Las flechas de dependencia siempre deben apuntar hacia adentro.

La Infraestructura (Web, DB) conoce a la Aplicación.

La Aplicación conoce al Dominio.

El Dominio no conoce a nadie.

Principio Clave: La dependencia siempre apunta hacia adentro. El Dominio no conoce la Aplicación o Infraestructura. La Aplicación conoce el Dominio, pero no la Infraestructura. La Infraestructura conoce la Aplicación y el Dominio.

```text
src/
└── main/
    └── java/
        └── org/
            └── pzyko/
                └── ejmspedidos/
                    │
                    ├── domain/                       <-- 1. EL NÚCLEO (100% Java Puro)
                    │   ├── model/
                    │   │   └── Pedidos.java          <-- Reglas de negocio. Cero dependencias externas.
                    │   └── exception/
                    │       └── PedidoInvalidoException.java
                    │
                    ├── application/                  <-- 2. LA APLICACIÓN (Agnóstica de Spring)
                    │   ├── ports/
                    │   │   ├── in/                   
                    │   │   │   ├── CrearPedidoPort.java
                    │   │   │   └── ConsultarPedidoPort.java
                    │   │   └── out/                  
                    │   │       └── PedidoRepositoryPort.java  
                    │   │
                    │   ├── usecases/                 
                    │   │   └── CrearPedidoUseCase.java     <-- POJO puro, inyección por constructor, ¡Sin @Service!
                    │   │
                    │   ├── dtos/                     
                    │   │   ├── request/
                    │   │   │   └── PedidoRequestDTO.java
                    │   │   └── response/
                    │   │       └── PedidoResponseDTO.java
                    │   │
                    │   ├── mapper/                   
                    │   │   └── PedidoAppMapper.java        <-- Mapea DTO <-> Dominio. Generado en Java puro.
                    │   │
                    │   ├── shared/                   
                    │   │   └── mapper/
                    │   │       └── AppDtoMapper.java       <-- Interfaz base genérica, exclusiva de Aplicación.
                    │   │
                    │   └── config/                   
                    │       └── AppMapperConfig.java        <-- MapStruct config SIN componentModel="spring".
                    │
                    └── infrastructure/               <-- 3. LA INFRAESTRUCTURA (El hogar de Spring)
                        ├── adapters/
                        │   ├── in/web/               
                        │   │   └── PedidoController.java   <-- @RestController. Solo habla con Puertos y DTOs.
                        │   │
                        │   └── out/persistence/      
                        │       ├── PedidoPersistenceAdapter.java  <-- @Component. Implementa el Puerto OUT.
                        │       ├── entity/
                        │       │   └── PedidoEntity.java          <-- @Entity, @Table, @Id de JPA.
                        │       ├── repository/
                        │       │   └── JpaPedidoRepository.java   <-- Extiende de JpaRepository (Spring Data).
                        │       └── mapper/
                        │           └── PedidoEntityMapper.java    <-- Mapea Dominio <-> Entity.
                        │
                        ├── shared/                   
                        │   └── mapper/
                        │       └── EntityDomainMapper.java        <-- Interfaz genérica, exclusiva de Infraestructura.
                        │
                        └── config/                   
                            ├── InfraMapperConfig.java             <-- MapStruct config CON componentModel="spring".
                            └── PedidoUseCaseConfig.java           <-- @Configuration. Aquí instanciamos con @Bean el UseCase y el AppMapper.
```