package com.example.bankhub

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

class MoreFragment : Fragment(R.layout.fragment_more) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<View>(R.id.cardEdv).setOnClickListener {
            findNavController().navigate(
                R.id.action_moreFragment_to_cardDetailFragment
            )
        }
    }
}

//fikir ver screen orieantationa
//parent button toolbar ve s verilir textview a ehtiuac yoxdu
//navigtiona layout elave et
//child navigationlari parent navigationa include edirik include uxari yaz
//ctrl alt L kodu seliqeye salir
//appbarconfigurationla hansi fragmentlerde back btn olmasin mueyyen ede bilirik
//argument default message verebde set message le mesaji veririrk
//animation  nav/actiona aid bax
//popupto ve popuptoinclusive
//launchsingletop

//add destination changed listener
//setfragment result ve +listener
//spread motion event
//selectable item background
//errorviewid (buttonu ve s item error zamani gostermek )
//sv viewstate
//hasnextrequest

//checkemptylist
//customview detayli arasdir
//setfragmentresult fikir ver
//argumentin altbolmeleri
//deeplink