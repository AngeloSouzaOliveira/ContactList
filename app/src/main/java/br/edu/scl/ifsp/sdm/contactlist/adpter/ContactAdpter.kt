package br.edu.scl.ifsp.sdm.contactlist.adpter
import android.view.LayoutInflater
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.TextView
import br.edu.scl.ifsp.sdm.contactlist.databinding.TileContactBinding
import br.edu.scl.ifsp.sdm.contactlist.model.Contact
import br.edu.scl.ifsp.sdm.contactlist.R.layout.tile_contact as tile_contact

class ContactAdapter(context: Context, private val contactList: MutableList<Contact>):
    ArrayAdapter<Contact>(context, tile_contact, contactList) {

        override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
            val contact = contactList[position]

            var contactTileView = convertView
            if (contactTileView == null) {
                var   tcb = TileContactBinding.inflate(
                    context.getSystemService(Context.LAYOUT_INFLATER_SERVICE) as LayoutInflater,
                    parent,
                    false
                )
                contactTileView = tcb.root

                val tileContactHolder = TileContactHolder(tcb.nameTv, tcb.emailTv)
                contactTileView.tag = tileContactHolder
            }

            val holder = contactTileView.tag as TileContactHolder
            holder.nameTv.text = contact.name
            holder.emailTv.text = contact.email

            return contactTileView
        }


        private data class TileContactHolder(val nameTv: TextView, val emailTv: TextView) {

        }


}