package com.example.ej26cardexroom.data.local

import kotlinx.coroutines.flow.Flow

class CardexRepository(
    private val materiaDao: MateriaDao,
    private val cardexDao: CardexDao
) {

    val materias: Flow<List<MateriaEntity>> = materiaDao.getAllMaterias()
    val materiasFaltantes: Flow<List<MateriaEntity>> = materiaDao.getMateriasFaltantes()
    val creditosAprobados: Flow<Int> = cardexDao.getCreditosAprobados()
    val promedio: Flow<Double> = cardexDao.getPromedio()

    fun getRegistros(): Flow<List<CardexDetalle>> = cardexDao.getAllDetalles()

    fun getRegistrosBySemestre(semestre: Int): Flow<List<CardexDetalle>> =
        cardexDao.getDetallesBySemestre(semestre)

    suspend fun insertRegistro(registro: CardexEntity) = cardexDao.insert(registro)
    suspend fun updateRegistro(registro: CardexEntity) = cardexDao.update(registro)
    suspend fun deleteRegistro(registro: CardexEntity) = cardexDao.delete(registro)
    suspend fun getRegistroById(id: Int) = cardexDao.getById(id)

    suspend fun seedMateriasSiNecesario() {
        // Cambiamos la condición para asegurar que se carguen las 46 materias proporcionadas
        if (materiaDao.countMaterias() < 46) {
            // 1. Catálogo completo de Materias (46 materias)
            materiaDao.insertAll(
                listOf(
                    MateriaEntity("ACF0901", "CALC.DIFER.", 5, 1),
                    MateriaEntity("AED1285", "FUND. DE PROG.", 5, 1),
                    MateriaEntity("ACA0907", "TALL.DE ETICA", 4, 1),
                    MateriaEntity("AEF1041", "MAT.DISCRETAS", 5, 1),
                    MateriaEntity("SCH1024", "TALL.ADMON.", 4, 1),
                    MateriaEntity("ACC0906", "FUND.INVEST.", 4, 1),
                    MateriaEntity("ACF0902", "CALC.INTEGRAL", 5, 2),
                    MateriaEntity("AEC1058", "QUIMICA", 4, 2),
                    MateriaEntity("AED1286", "PROG. ORIEN. A OBJ.", 5, 2),
                    MateriaEntity("ACF0903", "ALG.LINEAL", 5, 2),
                    MateriaEntity("ACD0908", "DESARROLLO SUSTENTABLE", 5, 2),
                    MateriaEntity("AEC1008", "CONTAB.FINANC.", 4, 2),
                    MateriaEntity("SCF1006", "FISICA GRAL.", 5, 2),
                    MateriaEntity("ACF0904", "CALC.VECTORIAL", 5, 3),
                    MateriaEntity("AED1026", "EST.DATOS", 5, 3),
                    MateriaEntity("SCA1026", "TALLER DE SIST.OPERA", 4, 3),
                    MateriaEntity("SCC1013", "INV.DE OPERAC.", 4, 3),
                    MateriaEntity("AEF1031", "FUND.BASES.DATOS", 5, 3),
                    MateriaEntity("SCD1018", "PRINC.ELEC.APLIC.DIG", 5, 3),
                    MateriaEntity("AEF1052", "PROB.Y ESTAD.", 5, 3),
                    MateriaEntity("ACF0905", "ECUAC.DIFER.", 5, 4),
                    MateriaEntity("SCC1017", "METOD.NUMERICOS", 4, 4),
                    MateriaEntity("SCD1027", "TOP.AVANZ.DE PROG.", 5, 4),
                    MateriaEntity("SCA1025", "TALLER.BASES.DATOS", 4, 4),
                    MateriaEntity("SCD1022", "SIMULACION", 5, 4),
                    MateriaEntity("SCD1003", "ARQ.DE COMPUTADORAS", 5, 4),
                    MateriaEntity("AEC1034", "FUND. DE TELEC.", 4, 4),
                    MateriaEntity("AEB1055", "PROG. WEB", 5, 5),
                    MateriaEntity("SCD1021", "REDES DE COMP.", 5, 5),
                    MateriaEntity("AEC1061", "SIST.OPERATIVOS", 4, 5),
                    MateriaEntity("SCC1007", "FUND. DE. ING. SOFT.", 4, 5),
                    MateriaEntity("SCB1001", "ADMON.BASE D.", 5, 5),
                    MateriaEntity("SCD1015", "LENG.Y AUTOM.I", 5, 5),
                    MateriaEntity("SCC1010", "GRAFICACION", 4, 6),
                    MateriaEntity("SCD1011", "ING.DE SOFTWARE", 5, 6),
                    MateriaEntity("SCC1014", "LENGUAJES DE INTERFAZ", 4, 6),
                    MateriaEntity("SCD1016", "LENGUAJES Y AUT, II", 5, 6),
                    MateriaEntity("SCD1004", "CONM.ENRUT.RED.DATOS", 5, 6),
                    MateriaEntity("SCC1005", "CULT.EMPRES.", 4, 6),
                    MateriaEntity("SCC1023", "SISTEMAS PROGR.", 4, 7),
                    MateriaEntity("ACA0909", "TALL.INVEST.I", 4, 7),
                    MateriaEntity("SCA1002", "ADMON.DE REDES", 4, 7),
                    MateriaEntity("SCC-1019", "PROG. LOG. Y FUNCIONAL", 4, 7),
                    MateriaEntity("SCG1009", "GEST. PROY.SOFT.", 6, 7),
                    MateriaEntity("WMD-2301", "PRO. PROY. Y PLNS. TECNOLOGICOS", 5, 7),
                    MateriaEntity("WMD-2302", "E-BUSINESS", 5, 7)
                )
            )

            // 2. Historial de Calificaciones
            val historial = listOf(
                CardexEntity(materiaClave = "ACF0901", semestreCursado = 1, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 70),
                CardexEntity(materiaClave = "AED1285", semestreCursado = 1, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 96),
                CardexEntity(materiaClave = "ACA0907", semestreCursado = 1, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 97),
                CardexEntity(materiaClave = "AEF1041", semestreCursado = 1, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 81),
                CardexEntity(materiaClave = "SCH1024", semestreCursado = 1, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 97),
                CardexEntity(materiaClave = "ACC0906", semestreCursado = 1, anio = 2022, periodo = "Agosto-Diciembre", calificacion = 95),
                CardexEntity(materiaClave = "ACF0902", semestreCursado = 2, anio = 2023, periodo = "Enero-Junio", calificacion = 70),
                CardexEntity(materiaClave = "AEC1058", semestreCursado = 2, anio = 2023, periodo = "Enero-Junio", calificacion = 70),
                CardexEntity(materiaClave = "AED1286", semestreCursado = 2, anio = 2023, periodo = "Enero-Junio", calificacion = 90),
                CardexEntity(materiaClave = "ACF0903", semestreCursado = 2, anio = 2023, periodo = "Enero-Junio", calificacion = 77),
                CardexEntity(materiaClave = "ACD0908", semestreCursado = 2, anio = 2023, periodo = "Enero-Junio", calificacion = 85),
                CardexEntity(materiaClave = "AEC1008", semestreCursado = 2, anio = 2023, periodo = "Enero-Junio", calificacion = 87),
                CardexEntity(materiaClave = "SCF1006", semestreCursado = 2, anio = 2023, periodo = "Enero-Junio", calificacion = 75),
                CardexEntity(materiaClave = "ACF0904", semestreCursado = 3, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 85),
                CardexEntity(materiaClave = "AED1026", semestreCursado = 3, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 87),
                CardexEntity(materiaClave = "SCA1026", semestreCursado = 3, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 84),
                CardexEntity(materiaClave = "SCC1013", semestreCursado = 3, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 77),
                CardexEntity(materiaClave = "AEF1031", semestreCursado = 3, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 85),
                CardexEntity(materiaClave = "SCD1018", semestreCursado = 3, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 91),
                CardexEntity(materiaClave = "AEF1052", semestreCursado = 3, anio = 2023, periodo = "Agosto-Diciembre", calificacion = 87),
                CardexEntity(materiaClave = "ACF0905", semestreCursado = 4, anio = 2024, periodo = "Enero-Junio", calificacion = 70),
                CardexEntity(materiaClave = "SCC1017", semestreCursado = 4, anio = 2024, periodo = "Enero-Junio", calificacion = 80),
                CardexEntity(materiaClave = "SCD1027", semestreCursado = 4, anio = 2024, periodo = "Enero-Junio", calificacion = 97),
                CardexEntity(materiaClave = "SCA1025", semestreCursado = 4, anio = 2024, periodo = "Enero-Junio", calificacion = 89),
                CardexEntity(materiaClave = "SCD1022", semestreCursado = 4, anio = 2024, periodo = "Enero-Junio", calificacion = 87),
                CardexEntity(materiaClave = "SCD1003", semestreCursado = 4, anio = 2024, periodo = "Enero-Junio", calificacion = 100),
                CardexEntity(materiaClave = "AEC1034", semestreCursado = 4, anio = 2024, periodo = "Enero-Junio", calificacion = 89),
                CardexEntity(materiaClave = "AEB1055", semestreCursado = 5, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 98),
                CardexEntity(materiaClave = "SCD1021", semestreCursado = 5, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 82),
                CardexEntity(materiaClave = "AEC1061", semestreCursado = 5, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 98),
                CardexEntity(materiaClave = "SCC1007", semestreCursado = 5, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 89),
                CardexEntity(materiaClave = "SCB1001", semestreCursado = 5, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 95),
                CardexEntity(materiaClave = "SCD1015", semestreCursado = 5, anio = 2024, periodo = "Agosto-Diciembre", calificacion = 70),
                CardexEntity(materiaClave = "SCC1010", semestreCursado = 6, anio = 2025, periodo = "Enero-Junio", calificacion = 87),
                CardexEntity(materiaClave = "SCD1011", semestreCursado = 6, anio = 2025, periodo = "Enero-Junio", calificacion = 85),
                CardexEntity(materiaClave = "SCC1014", semestreCursado = 6, anio = 2025, periodo = "Enero-Junio", calificacion = 91),
                CardexEntity(materiaClave = "SCD1016", semestreCursado = 6, anio = 2025, periodo = "Enero-Junio", calificacion = 90),
                CardexEntity(materiaClave = "SCD1004", semestreCursado = 6, anio = 2025, periodo = "Enero-Junio", calificacion = 93),
                CardexEntity(materiaClave = "SCC1005", semestreCursado = 6, anio = 2025, periodo = "Enero-Junio", calificacion = 95),
                CardexEntity(materiaClave = "SCC1023", semestreCursado = 7, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 73),
                CardexEntity(materiaClave = "ACA0909", semestreCursado = 7, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 88),
                CardexEntity(materiaClave = "SCA1002", semestreCursado = 7, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 85),
                CardexEntity(materiaClave = "SCC-1019", semestreCursado = 7, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 88),
                CardexEntity(materiaClave = "SCG1009", semestreCursado = 7, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 99),
                CardexEntity(materiaClave = "WMD-2301", semestreCursado = 7, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 92),
                CardexEntity(materiaClave = "WMD-2302", semestreCursado = 7, anio = 2025, periodo = "Agosto-Diciembre", calificacion = 87)
            )

            historial.forEach {
                try { cardexDao.insert(it) } catch (e: Exception) { /* Ignorar si ya existe */ }
            }
        }
    }
}
