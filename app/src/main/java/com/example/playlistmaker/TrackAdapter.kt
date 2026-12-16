package com.example.playlistmaker

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class TrackAdapter(private val tracks: List<Track>, private val onClick: (Track) -> Unit) :
    RecyclerView.Adapter<TrackAdapter.TrackViewHolder>() {
    private val dateFormat by lazy { SimpleDateFormat("mm:ss", Locale.getDefault()) }

    class TrackViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val trackImage: ImageView = itemView.findViewById(R.id.trackImage)
        val trackName: TextView = itemView.findViewById(R.id.trackName)
        val artistName: TextView = itemView.findViewById(R.id.artistName)
        val trackTime: TextView = itemView.findViewById(R.id.trackTime)
        val enterArtist: ImageView = itemView.findViewById(R.id.enterArtist)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TrackViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_track, parent, false)
        return TrackViewHolder(view)
    }

    fun Context.dpToPx(dp: Int): Int {
        return (dp * resources.displayMetrics.density).toInt()
    }

    override fun onBindViewHolder(holder: TrackViewHolder, position: Int) {
        val track = tracks[position]
        holder.itemView.setOnClickListener {
            onClick(track)
        }
        holder.trackName.text = track.trackName
        holder.artistName.text = track.artistName
        holder.trackTime.text = dateFormat.format(Date(track.trackTimeMillis))
        Glide.with(holder.itemView.context)
            .load(track.artworkUrl100)
            .placeholder(R.drawable.ic_placeholder)
            .centerInside()
            .transform(RoundedCorners(holder.itemView.context.dpToPx(10)))
            .into(holder.trackImage)

    }

    override fun getItemCount(): Int {
        return tracks.size
    }
}