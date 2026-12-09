package com.example.cravelthy.data;

import com.example.cravelthy.R;
import com.example.cravelthy.models.Receta;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.cravelthy.utils.SessionManager;

import java.util.HashSet;
import java.util.Set;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RecetasData {

    private static ArrayList<Receta> listaRecetas;

    public static ArrayList<Receta> obtenerRecetas() {
        if (listaRecetas == null) {
            listaRecetas = new ArrayList<>();

            // =========================
            // DESAYUNOS
            // =========================

            // 1
            ArrayList<String> ingredientes1 = new ArrayList<>();
            ingredientes1.add("Pan integral");
            ingredientes1.add("Tomate maduro");
            ingredientes1.add("Jamón serrano");
            ingredientes1.add("Aceite de oliva virgen extra");
            ingredientes1.add("Sal");

            ArrayList<String> pasos1 = new ArrayList<>();
            pasos1.add("Tostar el pan integral.");
            pasos1.add("Rallar el tomate y añadir una pizca de sal.");
            pasos1.add("Untar el tomate sobre el pan.");
            pasos1.add("Añadir el jamón serrano y un chorrito de aceite de oliva.");

            ArrayList<String> alergias1 = new ArrayList<>();
            alergias1.add("Gluten");

            Receta receta1 = new Receta(
                    1,
                    "Tostada de tomate, jamón y aceite",
                    "Desayunos",
                    "8 min",
                    "Fácil",
                    R.drawable.img_tostada_tomate_jamon,
                    ingredientes1,
                    pasos1,
                    alergias1,
                    true,
                    false
            );

            // 2
            ArrayList<String> ingredientes2 = new ArrayList<>();
            ingredientes2.add("2 huevos");
            ingredientes2.add("Pavo en lonchas");
            ingredientes2.add("Aceite de oliva");
            ingredientes2.add("Sal");

            ArrayList<String> pasos2 = new ArrayList<>();
            pasos2.add("Batir los huevos con una pizca de sal.");
            pasos2.add("Trocear el pavo y mezclarlo con el huevo.");
            pasos2.add("Cocinar la mezcla en una sartén con un poco de aceite.");
            pasos2.add("Doblar la tortilla y servir caliente.");

            ArrayList<String> alergias2 = new ArrayList<>();
            alergias2.add("Huevo");

            Receta receta2 = new Receta(
                    2,
                    "Tortilla francesa con pavo",
                    "Desayunos",
                    "10 min",
                    "Fácil",
                    R.drawable.img_tortilla_pavo,
                    ingredientes2,
                    pasos2,
                    alergias2,
                    false,
                    false
            );

            // 3
            ArrayList<String> ingredientes3 = new ArrayList<>();
            ingredientes3.add("Yogur natural");
            ingredientes3.add("Plátano");
            ingredientes3.add("Cereales integrales");
            ingredientes3.add("Miel");

            ArrayList<String> pasos3 = new ArrayList<>();
            pasos3.add("Colocar el yogur en un bol.");
            pasos3.add("Cortar el plátano en rodajas.");
            pasos3.add("Añadir los cereales integrales.");
            pasos3.add("Mezclar y añadir un poco de miel si se desea.");

            ArrayList<String> alergias3 = new ArrayList<>();
            alergias3.add("Lactosa");
            alergias3.add("Gluten");

            Receta receta3 = new Receta(
                    3,
                    "Yogur con plátano y cereales",
                    "Desayunos",
                    "5 min",
                    "Fácil",
                    R.drawable.img_yogur_platano_cereales,
                    ingredientes3,
                    pasos3,
                    alergias3,
                    false,
                    false
            );

            // 4
            ArrayList<String> ingredientes4 = new ArrayList<>();
            ingredientes4.add("Plátano");
            ingredientes4.add("Leche");
            ingredientes4.add("Copos de avena");
            ingredientes4.add("Canela");

            ArrayList<String> pasos4 = new ArrayList<>();
            pasos4.add("Pelar y trocear el plátano.");
            pasos4.add("Añadir en una batidora el plátano, la leche y la avena.");
            pasos4.add("Batir hasta obtener una textura suave.");
            pasos4.add("Servir frío con un poco de canela.");

            ArrayList<String> alergias4 = new ArrayList<>();
            alergias4.add("Gluten");
            alergias4.add("Lactosa");

            Receta receta4 = new Receta(
                    4,
                    "Batido de plátano y avena",
                    "Desayunos",
                    "7 min",
                    "Fácil",
                    R.drawable.img_batido_platano_avena,
                    ingredientes4,
                    pasos4,
                    alergias4,
                    false,
                    false
            );

            // 5
            ArrayList<String> ingredientes5 = new ArrayList<>();
            ingredientes5.add("Copos de avena");
            ingredientes5.add("1 huevo");
            ingredientes5.add("Plátano");
            ingredientes5.add("Leche");
            ingredientes5.add("Canela");

            ArrayList<String> pasos5 = new ArrayList<>();
            pasos5.add("Triturar la avena con el huevo, el plátano y un poco de leche.");
            pasos5.add("Calentar una sartén antiadherente.");
            pasos5.add("Verter pequeñas porciones de masa.");
            pasos5.add("Cocinar por ambos lados hasta que estén doradas.");

            ArrayList<String> alergias5 = new ArrayList<>();
            alergias5.add("Gluten");
            alergias5.add("Huevo");

            Receta receta5 = new Receta(
                    5,
                    "Pancakes de avena y huevo",
                    "Desayunos",
                    "20 min",
                    "Media",
                    R.drawable.img_pancakes_avena_huevo,
                    ingredientes5,
                    pasos5,
                    alergias5,
                    true,
                    false
            );

            // 6
            ArrayList<String> ingredientes6 = new ArrayList<>();
            ingredientes6.add("2 huevos");
            ingredientes6.add("Champiñones laminados");
            ingredientes6.add("Aceite de oliva");
            ingredientes6.add("Sal");
            ingredientes6.add("Pimienta");

            ArrayList<String> pasos6 = new ArrayList<>();
            pasos6.add("Saltear los champiñones con un poco de aceite.");
            pasos6.add("Batir los huevos con sal.");
            pasos6.add("Añadir los huevos a la sartén.");
            pasos6.add("Remover suavemente hasta que estén cocinados.");

            ArrayList<String> alergias6 = new ArrayList<>();
            alergias6.add("Huevo");

            Receta receta6 = new Receta(
                    6,
                    "Huevos revueltos con champiñones",
                    "Desayunos",
                    "12 min",
                    "Fácil",
                    R.drawable.img_huevos_revueltos_champinones,
                    ingredientes6,
                    pasos6,
                    alergias6,
                    false,
                    false
            );

            // =========================
            // ALMUERZOS
            // =========================

            // 7
            ArrayList<String> ingredientes7 = new ArrayList<>();
            ingredientes7.add("Pechuga de pollo");
            ingredientes7.add("Arroz integral");
            ingredientes7.add("Lechuga o canónigos");
            ingredientes7.add("Tomate");
            ingredientes7.add("Zanahoria");
            ingredientes7.add("Aceite de oliva");
            ingredientes7.add("Sal y pimienta");

            ArrayList<String> pasos7 = new ArrayList<>();
            pasos7.add("Cocer el arroz integral.");
            pasos7.add("Cocinar la pechuga de pollo a la plancha.");
            pasos7.add("Cortar las verduras.");
            pasos7.add("Montar el bowl con arroz, pollo y verduras.");

            ArrayList<String> alergias7 = new ArrayList<>();

            Receta receta7 = new Receta(
                    7,
                    "Bowl de pollo con arroz integral",
                    "Almuerzos",
                    "25 min",
                    "Media",
                    R.drawable.img_bowl_pollo_arroz_integral,
                    ingredientes7,
                    pasos7,
                    alergias7,
                    true,
                    false
            );

            // 8
            ArrayList<String> ingredientes8 = new ArrayList<>();
            ingredientes8.add("Pasta integral");
            ingredientes8.add("Pechuga de pollo");
            ingredientes8.add("Calabacín");
            ingredientes8.add("Pimiento");
            ingredientes8.add("Tomate triturado");
            ingredientes8.add("Aceite de oliva");
            ingredientes8.add("Sal");

            ArrayList<String> pasos8 = new ArrayList<>();
            pasos8.add("Cocer la pasta integral.");
            pasos8.add("Cocinar el pollo en trozos.");
            pasos8.add("Saltear las verduras.");
            pasos8.add("Mezclar la pasta con el pollo, las verduras y el tomate.");

            ArrayList<String> alergias8 = new ArrayList<>();
            alergias8.add("Gluten");

            Receta receta8 = new Receta(
                    8,
                    "Pasta integral con pollo y verduras",
                    "Almuerzos",
                    "25 min",
                    "Fácil",
                    R.drawable.img_pasta_pollo_verduras,
                    ingredientes8,
                    pasos8,
                    alergias8,
                    false,
                    false
            );

            // 9
            ArrayList<String> ingredientes9 = new ArrayList<>();
            ingredientes9.add("Tortilla integral");
            ingredientes9.add("Pechuga de pollo");
            ingredientes9.add("Aguacate");
            ingredientes9.add("Lechuga");
            ingredientes9.add("Tomate");
            ingredientes9.add("Aceite de oliva");
            ingredientes9.add("Sal");

            ArrayList<String> pasos9 = new ArrayList<>();
            pasos9.add("Cocinar el pollo a la plancha.");
            pasos9.add("Cortar el aguacate, tomate y lechuga.");
            pasos9.add("Colocar los ingredientes sobre la tortilla.");
            pasos9.add("Enrollar el wrap y servir.");

            ArrayList<String> alergias9 = new ArrayList<>();
            alergias9.add("Gluten");

            Receta receta9 = new Receta(
                    9,
                    "Wrap de pollo y aguacate",
                    "Almuerzos",
                    "15 min",
                    "Fácil",
                    R.drawable.img_wrap_pollo_aguacate,
                    ingredientes9,
                    pasos9,
                    alergias9,
                    false,
                    false
            );

            // 10
            ArrayList<String> ingredientes10 = new ArrayList<>();
            ingredientes10.add("Arroz");
            ingredientes10.add("Ternera en tiras");
            ingredientes10.add("Pimiento");
            ingredientes10.add("Zanahoria");
            ingredientes10.add("Cebolla");
            ingredientes10.add("Aceite de oliva");
            ingredientes10.add("Sal");

            ArrayList<String> pasos10 = new ArrayList<>();
            pasos10.add("Cocer el arroz.");
            pasos10.add("Saltear la ternera con un poco de aceite.");
            pasos10.add("Añadir las verduras cortadas.");
            pasos10.add("Mezclar con el arroz y servir caliente.");

            ArrayList<String> alergias10 = new ArrayList<>();

            Receta receta10 = new Receta(
                    10,
                    "Arroz con ternera y verduras",
                    "Almuerzos",
                    "30 min",
                    "Media",
                    R.drawable.img_arroz_ternera_verduras,
                    ingredientes10,
                    pasos10,
                    alergias10,
                    false,
                    false
            );

            // 11
            ArrayList<String> ingredientes11 = new ArrayList<>();
            ingredientes11.add("Láminas de lasaña");
            ingredientes11.add("Carne picada magra");
            ingredientes11.add("Calabacín");
            ingredientes11.add("Berenjena");
            ingredientes11.add("Tomate triturado");
            ingredientes11.add("Queso rallado");
            ingredientes11.add("Aceite de oliva");
            ingredientes11.add("Sal");

            ArrayList<String> pasos11 = new ArrayList<>();
            pasos11.add("Cocinar la carne con el tomate triturado.");
            pasos11.add("Saltear el calabacín y la berenjena.");
            pasos11.add("Montar capas de pasta, carne y verduras.");
            pasos11.add("Añadir queso y hornear hasta gratinar.");

            ArrayList<String> alergias11 = new ArrayList<>();
            alergias11.add("Gluten");
            alergias11.add("Lactosa");

            Receta receta11 = new Receta(
                    11,
                    "Lasaña vegetal ligera con carne",
                    "Almuerzos",
                    "45 min",
                    "Difícil",
                    R.drawable.img_lasana_vegetal_carne,
                    ingredientes11,
                    pasos11,
                    alergias11,
                    false,
                    false
            );

            // 12
            ArrayList<String> ingredientes12 = new ArrayList<>();
            ingredientes12.add("Pechuga de pollo");
            ingredientes12.add("Arroz");
            ingredientes12.add("Yogur natural");
            ingredientes12.add("Curry suave");
            ingredientes12.add("Cebolla");
            ingredientes12.add("Aceite de oliva");
            ingredientes12.add("Sal");

            ArrayList<String> pasos12 = new ArrayList<>();
            pasos12.add("Cocer el arroz.");
            pasos12.add("Cocinar el pollo con cebolla.");
            pasos12.add("Añadir yogur natural y curry suave.");
            pasos12.add("Servir el pollo junto al arroz.");

            ArrayList<String> alergias12 = new ArrayList<>();
            alergias12.add("Lactosa");

            Receta receta12 = new Receta(
                    12,
                    "Pollo al curry suave con arroz",
                    "Almuerzos",
                    "35 min",
                    "Media",
                    R.drawable.img_pollo_curry_arroz,
                    ingredientes12,
                    pasos12,
                    alergias12,
                    true,
                    false
            );

            // =========================
            // CENAS
            // =========================

            // 13
            ArrayList<String> ingredientes13 = new ArrayList<>();
            ingredientes13.add("Pechuga de pollo");
            ingredientes13.add("Patatas");
            ingredientes13.add("Limón");
            ingredientes13.add("Ajo");
            ingredientes13.add("Aceite de oliva");
            ingredientes13.add("Sal");
            ingredientes13.add("Pimienta");
            ingredientes13.add("Perejil");

            ArrayList<String> pasos13 = new ArrayList<>();
            pasos13.add("Cortar las patatas y colocarlas en una bandeja.");
            pasos13.add("Añadir aceite, sal, ajo y un poco de limón.");
            pasos13.add("Colocar el pollo encima y hornear.");
            pasos13.add("Servir con perejil y un poco más de limón.");

            ArrayList<String> alergias13 = new ArrayList<>();

            Receta receta13 = new Receta(
                    13,
                    "Pollo al limón con patatas al horno",
                    "Cenas",
                    "35 min",
                    "Media",
                    R.drawable.img_pollo_limon_patatas,
                    ingredientes13,
                    pasos13,
                    alergias13,
                    false,
                    false
            );

            // 14
            ArrayList<String> ingredientes14 = new ArrayList<>();
            ingredientes14.add("Tortillas integrales");
            ingredientes14.add("Pechuga de pollo");
            ingredientes14.add("Lechuga");
            ingredientes14.add("Tomate");
            ingredientes14.add("Aguacate");
            ingredientes14.add("Yogur natural o salsa ligera");
            ingredientes14.add("Sal");

            ArrayList<String> pasos14 = new ArrayList<>();
            pasos14.add("Cocinar el pollo en tiras.");
            pasos14.add("Cortar la lechuga, tomate y aguacate.");
            pasos14.add("Rellenar las tortillas con los ingredientes.");
            pasos14.add("Añadir un poco de salsa ligera y servir.");

            ArrayList<String> alergias14 = new ArrayList<>();
            alergias14.add("Gluten");

            Receta receta14 = new Receta(
                    14,
                    "Tacos saludables de pollo",
                    "Cenas",
                    "25 min",
                    "Fácil",
                    R.drawable.img_tacos_saludables_pollo,
                    ingredientes14,
                    pasos14,
                    alergias14,
                    true,
                    false
            );

            // 15
            ArrayList<String> ingredientes15 = new ArrayList<>();
            ingredientes15.add("Huevos");
            ingredientes15.add("Jamón serrano en taquitos");
            ingredientes15.add("Champiñones");
            ingredientes15.add("Aceite de oliva");
            ingredientes15.add("Sal");
            ingredientes15.add("Pimienta");

            ArrayList<String> pasos15 = new ArrayList<>();
            pasos15.add("Saltear los champiñones con aceite.");
            pasos15.add("Añadir el jamón en taquitos.");
            pasos15.add("Incorporar los huevos batidos.");
            pasos15.add("Remover hasta que el revuelto esté cocinado.");

            ArrayList<String> alergias15 = new ArrayList<>();
            alergias15.add("Huevo");

            Receta receta15 = new Receta(
                    15,
                    "Revuelto de huevos con jamón y champiñones",
                    "Cenas",
                    "15 min",
                    "Fácil",
                    R.drawable.img_revuelto_jamon_champinones,
                    ingredientes15,
                    pasos15,
                    alergias15,
                    false,
                    false
            );

            // 16
            ArrayList<String> ingredientes16 = new ArrayList<>();
            ingredientes16.add("Ternera en tiras");
            ingredientes16.add("Arroz");
            ingredientes16.add("Pimiento");
            ingredientes16.add("Zanahoria");
            ingredientes16.add("Cebolla");
            ingredientes16.add("Aceite de oliva");
            ingredientes16.add("Sal");
            ingredientes16.add("Pimienta");

            ArrayList<String> pasos16 = new ArrayList<>();
            pasos16.add("Cocer el arroz.");
            pasos16.add("Saltear la ternera con aceite.");
            pasos16.add("Añadir las verduras cortadas.");
            pasos16.add("Mezclar con el arroz y servir.");

            ArrayList<String> alergias16 = new ArrayList<>();

            Receta receta16 = new Receta(
                    16,
                    "Ternera salteada con arroz y verduras",
                    "Cenas",
                    "30 min",
                    "Media",
                    R.drawable.img_ternera_arroz_verduras,
                    ingredientes16,
                    pasos16,
                    alergias16,
                    false,
                    false
            );

            // 17
            ArrayList<String> ingredientes17 = new ArrayList<>();
            ingredientes17.add("Base integral de pizza");
            ingredientes17.add("Tomate triturado");
            ingredientes17.add("Mozzarella");
            ingredientes17.add("Pechuga de pavo o pollo");
            ingredientes17.add("Champiñones");
            ingredientes17.add("Orégano");
            ingredientes17.add("Aceite de oliva");

            ArrayList<String> pasos17 = new ArrayList<>();
            pasos17.add("Cubrir la base integral con tomate triturado.");
            pasos17.add("Añadir mozzarella, pavo o pollo y champiñones.");
            pasos17.add("Espolvorear orégano.");
            pasos17.add("Hornear hasta que la base esté crujiente.");

            ArrayList<String> alergias17 = new ArrayList<>();
            alergias17.add("Gluten");
            alergias17.add("Lactosa");

            Receta receta17 = new Receta(
                    17,
                    "Pizza saludable con base integral",
                    "Cenas",
                    "45 min",
                    "Difícil",
                    R.drawable.img_pizza_saludable_integral,
                    ingredientes17,
                    pasos17,
                    alergias17,
                    false,
                    false
            );

            // 18
            ArrayList<String> ingredientes18 = new ArrayList<>();
            ingredientes18.add("Pechuga de pollo");
            ingredientes18.add("Queso fresco o bajo en grasa");
            ingredientes18.add("Espinacas");
            ingredientes18.add("Aceite de oliva");
            ingredientes18.add("Sal");
            ingredientes18.add("Pimienta");

            ArrayList<String> pasos18 = new ArrayList<>();
            pasos18.add("Abrir la pechuga sin cortarla del todo.");
            pasos18.add("Rellenarla con queso y espinacas.");
            pasos18.add("Cocinarla en sartén o al horno.");
            pasos18.add("Servir caliente cuando esté bien hecha.");

            ArrayList<String> alergias18 = new ArrayList<>();
            alergias18.add("Lactosa");

            Receta receta18 = new Receta(
                    18,
                    "Pechuga rellena de queso y espinacas",
                    "Cenas",
                    "40 min",
                    "Difícil",
                    R.drawable.img_pechuga_queso_espinacas,
                    ingredientes18,
                    pasos18,
                    alergias18,
                    false,
                    false
            );

            // =========================
            // SNACKS
            // =========================

            // 19
            ArrayList<String> ingredientes19 = new ArrayList<>();
            ingredientes19.add("Yogur natural");
            ingredientes19.add("Miel");
            ingredientes19.add("Nueces");
            ingredientes19.add("Canela");

            ArrayList<String> pasos19 = new ArrayList<>();
            pasos19.add("Colocar el yogur en un bol.");
            pasos19.add("Añadir una cucharadita de miel.");
            pasos19.add("Incorporar las nueces troceadas.");
            pasos19.add("Mezclar y añadir canela si se desea.");

            ArrayList<String> alergias19 = new ArrayList<>();
            alergias19.add("Lactosa");
            alergias19.add("Frutos secos");

            Receta receta19 = new Receta(
                    19,
                    "Yogur natural con miel y nueces",
                    "Snacks",
                    "5 min",
                    "Fácil",
                    R.drawable.img_yogur_miel_nueces,
                    ingredientes19,
                    pasos19,
                    alergias19,
                    false,
                    false
            );

            // 20
            ArrayList<String> ingredientes20 = new ArrayList<>();
            ingredientes20.add("Tomate maduro");
            ingredientes20.add("Pepino");
            ingredientes20.add("Pimiento verde");
            ingredientes20.add("Ajo");
            ingredientes20.add("Aceite de oliva");
            ingredientes20.add("Vinagre");
            ingredientes20.add("Sal");

            ArrayList<String> pasos20 = new ArrayList<>();
            pasos20.add("Lavar y trocear las verduras.");
            pasos20.add("Triturar tomate, pepino, pimiento y ajo.");
            pasos20.add("Añadir aceite, vinagre y sal.");
            pasos20.add("Servir frío en un vaso.");

            ArrayList<String> alergias20 = new ArrayList<>();

            Receta receta20 = new Receta(
                    20,
                    "Gazpacho andaluz en vaso",
                    "Snacks",
                    "10 min",
                    "Fácil",
                    R.drawable.img_gazpacho,
                    ingredientes20,
                    pasos20,
                    alergias20,
                    true,
                    false
            );

            // 21
            ArrayList<String> ingredientes21 = new ArrayList<>();
            ingredientes21.add("Pan integral pequeño");
            ingredientes21.add("Pavo en lonchas");
            ingredientes21.add("Queso fresco");
            ingredientes21.add("Tomate");
            ingredientes21.add("Aceite de oliva");

            ArrayList<String> pasos21 = new ArrayList<>();
            pasos21.add("Abrir el pan integral.");
            pasos21.add("Añadir tomate en rodajas.");
            pasos21.add("Colocar el pavo y el queso fresco.");
            pasos21.add("Añadir un poco de aceite de oliva.");

            ArrayList<String> alergias21 = new ArrayList<>();
            alergias21.add("Gluten");
            alergias21.add("Lactosa");

            Receta receta21 = new Receta(
                    21,
                    "Montadito integral de pavo y queso fresco",
                    "Snacks",
                    "8 min",
                    "Fácil",
                    R.drawable.img_montadito_pavo_queso,
                    ingredientes21,
                    pasos21,
                    alergias21,
                    false,
                    false
            );

            // 22
            ArrayList<String> ingredientes22 = new ArrayList<>();
            ingredientes22.add("Fruta de temporada");
            ingredientes22.add("Almendras");
            ingredientes22.add("Miel");

            ArrayList<String> pasos22 = new ArrayList<>();
            pasos22.add("Lavar y cortar la fruta.");
            pasos22.add("Colocarla en un bol.");
            pasos22.add("Añadir almendras.");
            pasos22.add("Añadir miel si se desea.");

            ArrayList<String> alergias22 = new ArrayList<>();
            alergias22.add("Frutos secos");

            Receta receta22 = new Receta(
                    22,
                    "Fruta de temporada con almendras",
                    "Snacks",
                    "5 min",
                    "Fácil",
                    R.drawable.img_fruta_almendras,
                    ingredientes22,
                    pasos22,
                    alergias22,
                    false,
                    false
            );

            // 23
            ArrayList<String> ingredientes23 = new ArrayList<>();
            ingredientes23.add("Hummus");
            ingredientes23.add("Picos integrales");
            ingredientes23.add("Zanahoria");
            ingredientes23.add("Aceite de oliva");
            ingredientes23.add("Pimentón");

            ArrayList<String> pasos23 = new ArrayList<>();
            pasos23.add("Colocar el hummus en un bol pequeño.");
            pasos23.add("Pelar y cortar la zanahoria en bastones.");
            pasos23.add("Servir con picos integrales.");
            pasos23.add("Añadir aceite o pimentón si se desea.");

            ArrayList<String> alergias23 = new ArrayList<>();
            alergias23.add("Gluten");

            Receta receta23 = new Receta(
                    23,
                    "Hummus con picos integrales y zanahoria",
                    "Snacks",
                    "8 min",
                    "Fácil",
                    R.drawable.img_hummus_zanahoria_picos,
                    ingredientes23,
                    pasos23,
                    alergias23,
                    false,
                    false
            );

            // 24
            ArrayList<String> ingredientes24 = new ArrayList<>();
            ingredientes24.add("Aceitunas aliñadas");
            ingredientes24.add("Queso fresco");
            ingredientes24.add("Orégano");
            ingredientes24.add("Aceite de oliva");

            ArrayList<String> pasos24 = new ArrayList<>();
            pasos24.add("Colocar las aceitunas en un plato pequeño.");
            pasos24.add("Cortar el queso fresco en dados.");
            pasos24.add("Mezclar con un poco de aceite de oliva.");
            pasos24.add("Añadir orégano y servir.");

            ArrayList<String> alergias24 = new ArrayList<>();
            alergias24.add("Lactosa");

            Receta receta24 = new Receta(
                    24,
                    "Aceitunas aliñadas con queso fresco",
                    "Snacks",
                    "5 min",
                    "Fácil",
                    R.drawable.img_aceitunas_queso_fresco,
                    ingredientes24,
                    pasos24,
                    alergias24,
                    false,
                    false
            );

            listaRecetas.add(receta1);
            listaRecetas.add(receta2);
            listaRecetas.add(receta3);
            listaRecetas.add(receta4);
            listaRecetas.add(receta5);
            listaRecetas.add(receta6);
            listaRecetas.add(receta7);
            listaRecetas.add(receta8);
            listaRecetas.add(receta9);
            listaRecetas.add(receta10);
            listaRecetas.add(receta11);
            listaRecetas.add(receta12);
            listaRecetas.add(receta13);
            listaRecetas.add(receta14);
            listaRecetas.add(receta15);
            listaRecetas.add(receta16);
            listaRecetas.add(receta17);
            listaRecetas.add(receta18);
            listaRecetas.add(receta19);
            listaRecetas.add(receta20);
            listaRecetas.add(receta21);
            listaRecetas.add(receta22);
            listaRecetas.add(receta23);
            listaRecetas.add(receta24);
        }

        return listaRecetas;
    }

    public static Receta buscarRecetaPorId(int id) {
        for (Receta receta : obtenerRecetas()) {
            if (receta.getId() == id) {
                return receta;
            }
        }
        return null;
    }

    public static void guardarFavoritos(Context context) {
        String correoActual = SessionManager.obtenerUsuarioActual(context);

        if (correoActual == null || correoActual.trim().isEmpty()) {
            return;
        }

        SharedPreferences prefs = context.getSharedPreferences("CravelthyPrefs", Context.MODE_PRIVATE);
        Set<String> favoritosIds = new HashSet<>();

        for (Receta receta : obtenerRecetas()) {
            if (receta.isEsFavorita()) {
                favoritosIds.add(String.valueOf(receta.getId()));
            }
        }

        prefs.edit().putStringSet("favoritos_" + correoActual, favoritosIds).apply();
    }

    public static void cargarFavoritos(Context context) {

        for (Receta receta : obtenerRecetas()) {
            receta.setEsFavorita(false);
        }

        String correoActual = SessionManager.obtenerUsuarioActual(context);

        if (correoActual == null || correoActual.trim().isEmpty()) {
            return;
        }

        SharedPreferences prefs = context.getSharedPreferences("CravelthyPrefs", Context.MODE_PRIVATE);
        Set<String> favoritosIds = prefs.getStringSet("favoritos_" + correoActual, new HashSet<>());

        for (Receta receta : obtenerRecetas()) {
            receta.setEsFavorita(favoritosIds.contains(String.valueOf(receta.getId())));
        }
    }

    public static boolean recetaCompatibleConAlergiasUsuario(Context context, Receta receta) {
        String correoActual = SessionManager.obtenerUsuarioActual(context);

        if (correoActual == null || correoActual.trim().isEmpty()) {
            return true;
        }

        SharedPreferences prefs = context.getSharedPreferences("CravelthyPrefs", Context.MODE_PRIVATE);
        String alergiasUsuario = prefs.getString("alergias_" + correoActual, "").trim();

        if (alergiasUsuario.isEmpty()) {
            return true;
        }

        if (receta.getAlergias() == null || receta.getAlergias().isEmpty()) {
            return true;
        }

        if (receta.getAlergias().size() == 1 && receta.getAlergias().get(0).equalsIgnoreCase("Ninguna")) {
            return true;
        }

        List<String> alergiasUsuarioLista = Arrays.asList(alergiasUsuario.split(","));

        for (String alergiaReceta : receta.getAlergias()) {
            for (String alergiaUsuario : alergiasUsuarioLista) {
                if (alergiaReceta.trim().equalsIgnoreCase(alergiaUsuario.trim())) {
                    return false;
                }
            }
        }

        return true;
    }
}