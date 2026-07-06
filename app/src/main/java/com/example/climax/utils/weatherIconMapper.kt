package com.example.climax.utils

import com.example.climax.R

object WeatherIconMapper {

    fun icon(code:Int):Int{

        return when(code){

            0->R.drawable.sunny

            1,2->R.drawable.partly_cloudy

            3->R.drawable.cloudy

            45->R.drawable.fog

            61,63,65->R.drawable.rain

            71,73->R.drawable.snow

            95->R.drawable.storm

            else->R.drawable.cloudy

        }

    }

}