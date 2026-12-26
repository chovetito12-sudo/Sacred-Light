package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.media.VoiceProfile

data class CoreFaithPillar(
    val id: String,
    val chipEn: String,
    val chipEs: String,
    val headingEn: String,
    val headingEs: String,
    val summaryEn: String,
    val summaryEs: String,
    val scriptureEn: String,
    val scriptureEs: String
)

object CoreFaithAndLovePrimerData {
    val pillars: List<CoreFaithPillar> = listOf(
        CoreFaithPillar(
            id = "jesus_love_respect",
            chipEn = "1. Jesus' Message of Love",
            chipEs = "1. Amor de Jesús",
            headingEn = "Jesus' Core Message: Love & Respect Everyone & Everything",
            headingEs = "El Mensaje de Jesús: Amar y Respetar a Todos y a Toda la Creación",
            summaryEn = "At the heart of Jesus' Gospel stand two inseparable commands: love God with all your heart, and love every neighbor as yourself (Matthew 22:37–39). Through the Good Samaritan, the Golden Rule, and forgiving seventy-times-seven, Jesus calls us to treat people of every race, background, and belief with dignity, mercy, and peace—and to care gently for every sparrow, lily, creature, and inch of God's Earth.",
            summaryEs = "En el centro del Evangelio de Jesús están dos mandamientos inseparables: amar a Dios con todo el corazón y amar a cada prójimo como a uno mismo (Mateo 22:37–39). Jesús nos llama a tratar a toda persona de cualquier raza o creencia con dignidad, perdón y paz, y a cuidar con ternura cada criatura y rincón de la Tierra de Dios.",
            scriptureEn = "“By this everyone will know that you are My disciples, if you love one another.” — John 13:35 • Matthew 6:26",
            scriptureEs = "«En esto conocerán todos que son mis discípulos: si se tienen amor los unos a los otros.» — Juan 13:35 • Mateo 6:26"
        ),
        CoreFaithPillar(
            id = "adoration_latria",
            chipEn = "2. Adoration (Latria)",
            chipEs = "2. Adoración (Latría)",
            headingEn = "Adoration (Latria) — Worship Belongs to God Alone",
            headingEs = "Adoración (Latría) — Solo a Dios se Adora",
            summaryEn = "Adoration (Greek: latria) is supreme divine worship, sacrifice, and total surrender of heart—offered EXCLUSIVELY to the One True God (Father, Son, and Holy Spirit). No saint, no angel, and not even Holy Mother Mary is ever worshipped as God. Every Christian prayer and every saint's life points straight to God alone.",
            summaryEs = "La Adoración (latría) es el culto supremo y entrega total que pertenece EXCLUSIVAMENTE a Dios (Padre, Hijo y Espíritu Santo). Jamás se adora como Dios a ningún santo, ángel ni a la Virgen María: toda vida santa conduce únicamente hacia Dios.",
            scriptureEn = "“You shall worship the Lord your God, and Him only shall you serve.” — Matthew 4:10",
            scriptureEs = "«Al Señor tu Dios adorarás, y solo a Él darás culto.» — Mateo 4:10"
        ),
        CoreFaithPillar(
            id = "dulia_veneration",
            chipEn = "3. Veneration (Dulia)",
            chipEs = "3. Veneración (Dulía)",
            headingEn = "Veneration (Dulia) — Loving Honor for Saints & Angels",
            headingEs = "Veneración (Dulía) — Respeto y Cariño a Santos y Ángeles",
            summaryEn = "Veneration (Greek: dulia) simply means deep love, honor, and gratitude—NEVER divine worship. Just as we frame photos of beloved grandparents, honor brave heroes, and ask friends to pray for us, Christians venerate the Saints, Martyrs, and Angels as faithful friends of God who cheer us on and pray alongside us before Christ.",
            summaryEs = "La Veneración (dulía) significa respeto profundo, cariño y gratitud—NUNCA adoración divina. Así como guardamos fotos de seres queridos y pedimos oración a un amigo, honramos a los Santos, Mártires y Ángeles como hermanos mayores que reflejan la luz de Cristo y oran con nosotros.",
            scriptureEn = "“We are surrounded by so great a cloud of witnesses... looking to Jesus.” — Hebrews 12:1–2",
            scriptureEs = "«Estamos rodeados de tan gran nube de testigos... con los ojos fijos en Jesús.» — Hebreos 12:1–2"
        ),
        CoreFaithPillar(
            id = "hyperdulia_mary",
            chipEn = "4. Hyperdulia (Mary)",
            chipEs = "4. Hiperdulía (María)",
            headingEn = "Hyperdulia — Highest Honor (Still Not Worship) for Mary",
            headingEs = "Hiperdulía — Máxima Veneración (Nunca Adoración) a María",
            summaryEn = "Hyperdulia means 'above ordinary veneration'—a unique, affectionate honor reserved for Holy Mother Mary because God chose her to bring Jesus into the world. Yet hyperdulia is still infinitely below adoration (latria): Mary is a beloved creature, not a goddess. Like the moon reflecting the sun, her only message is: “Do whatever He tells you” (John 2:5).",
            summaryEs = "Hiperdulía significa una veneración especial y cariñosa reservada a la Virgen María porque Dios la eligió como Madre de Jesús. Sigue estando infinitamente por debajo de la adoración (latría): María no es una diosa, sino la humilde servidora que siempre nos señala a su Hijo: «Hagan lo que Él les diga» (Juan 2:5).",
            scriptureEn = "“From now on all generations will call me blessed, for the Mighty One has done great things for me.” — Luke 1:48–49",
            scriptureEs = "«Desde ahora me llamarán dichosa todas las generaciones, porque el Poderoso ha hecho obras grandes en mí.» — Lucas 1:48–49"
        ),
        CoreFaithPillar(
            id = "meaning_christian",
            chipEn = "5. Being Christian",
            chipEs = "5. Ser Cristiano",
            headingEn = "What It Means to Be Christian — Living Like Christ Every Day",
            headingEs = "Qué Significa Ser Cristiano — Vivir Como Cristo Cada Día",
            summaryEn = "The word “Christian” (Greek: Christianos, Acts 11:26) literally means “little Christ” or “follower of the Anointed One.” Being Christian is not merely a label or argument—it is walking daily in the footsteps of Jesus: loving God with humility, welcoming the poor and lonely, forgiving enemies, speaking truth with gentleness, protecting the vulnerable and God's creation, and trusting in Christ's saving grace, mercy, and resurrection.",
            summaryEs = "La palabra «cristiano» (griego Christianós, Hechos 11:26) significa «seguidor de Cristo» o «pequeño Cristo». Ser cristiano no es solo una etiqueta, sino caminar diariamente tras las huellas de Jesús: amar a Dios con humildad, acoger al pobre y al solitario, perdonar de corazón, hablar la verdad con ternura, proteger la vida y la creación de Dios, y confiar en la gracia, misericordia y resurrección de Cristo.",
            scriptureEn = "“The disciples were first called Christians in Antioch... Walk in love, just as Christ loved us.” — Acts 11:26 • Ephesians 5:2",
            scriptureEs = "«En Antioquía fue donde por primera vez se llamó cristianos a los discípulos... Caminen en el amor, como Cristo nos amó.» — Hechos 11:26 • Efesios 5:2"
        ),
        CoreFaithPillar(
            id = "meaning_catholic",
            chipEn = "6. Meaning of 'Catholic'",
            chipEs = "6. Significado de «Católico»",
            headingEn = "“Catholic” (Katholikos) Means “Universal — For All People”",
            headingEs = "«Católico» (Katholikós) Significa «Universal — Para Todos»",
            summaryEn = "The word “Catholic” comes from the ancient Greek katholikos (kat' holon), meaning “universal” or “according to the whole.” First written by St. Ignatius of Antioch around 107 AD, it celebrates a faith with open arms—not restricted to one nation, race, language, or tribe, but welcoming every single human family across the whole earth in love and unity.",
            summaryEs = "La palabra «católico» proviene del griego antiguo katholikós (kat' holon), que significa «universal» o «según el todo». Usada ya por San Ignacio de Antioquía hacia el año 107 d.C., expresa una fe con brazos abiertos a toda nación, cultura, idioma y familia humana en unidad y respeto.",
            scriptureEn = "“There is neither Jew nor Greek... for you are all one in Christ Jesus.” — Galatians 3:28",
            scriptureEs = "«Ya no hay judío ni griego... porque todos ustedes son uno en Cristo Jesús.» — Gálatas 3:28"
        ),
        CoreFaithPillar(
            id = "ecumenism_unity",
            chipEn = "7. Ecumenism",
            chipEs = "7. Ecumenismo",
            headingEn = "Ecumenism — Walking Together in Christ's Prayer for Unity",
            headingEs = "Ecumenismo — Caminando Juntos en la Oración de Jesús por la Unidad",
            summaryEn = "Ecumenism (from the Greek oikoumenē, “the whole inhabited world”) is the joyful, humble effort among Catholic, Orthodox, Protestant, Anglican, Evangelical, Ethiopian Tewahedo, and all Christian communities—as well as respectful dialogue with neighbors of every faith—to heal divisions, listen with charity, pray together, and serve the poor and Earth side by side. Ecumenism never forces uniformity or abandons truth; instead it honors what unites us in Christ's love and fulfills Jesus' own prayer on the night before the Cross: “that they may all be one.”",
            summaryEs = "El Ecumenismo (del griego oikoumenē, «toda la tierra habitada») es el esfuerzo alegre y humilde entre comunidades católicas, ortodoxas, protestantes, anglicanas, evangélicas, etíopes y todos los cristianos—junto al diálogo respetuoso con personas de toda fe—para sanar divisiones, escucharse con caridad, orar unidos y servir juntos a los pobres y a la Tierra. El ecumenismo no borra la verdad ni la identidad, sino que celebra lo que nos une en el amor de Cristo y cumple la oración de Jesús: «que todos sean uno».",
            scriptureEn = "“Father, may they all be one, as You are in Me and I am in You, so that the world may believe.” — John 17:21 • Ephesians 4:3–6",
            scriptureEs = "«Padre, que todos sean uno, como Tú en Mí y Yo en Ti, para que el mundo crea.» — Juan 17:21 • Efesios 4:3–6"
        )
    )
}

/**
 * Welcoming front-of-app card on TodayScreen clearly explaining Jesus' message of love first,
 * followed by Adoration (Latria), Veneration (Dulia), Hyperdulia, What It Means to Be Christian,
 * the universal meaning of "Catholic", and Ecumenism.
 */
@Composable
fun CoreFaithAndLovePrimerCard(
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onOpenEarthCare: () -> Unit,
    onOpenConverse: () -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(true) }
    var selectedIdx by remember { mutableIntStateOf(0) }
    val active = CoreFaithAndLovePrimerData.pillars[selectedIdx]
    val audioId = "core_faith_primer_${active.id}"
    val isSpeaking = speakingId == audioId

    Card(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("today_core_faith_primer_card")
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable { expanded = !expanded },
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = CircleShape,
                    modifier = Modifier.size(40.dp)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (isEs) {
                            "Corazón de la Fe: Amor, Dulía, Cristiano, Católico y Ecumenismo"
                        } else {
                            "Heart of the Faith: Jesus' Love, Dulia, Christian, Catholic & Ecumenism"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isEs) {
                            "Amor a todos y la Tierra • Adoración solo a Dios • Cristiano, «Católico» y Ecumenismo"
                        } else {
                            "Love for all & Earth • Worship God alone • Christian, “Catholic” & Ecumenism"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Icon(
                    imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                    contentDescription = if (expanded) "Collapse" else "Expand",
                    tint = MaterialTheme.colorScheme.primary
                )
            }

            AnimatedVisibility(visible = expanded) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        itemsIndexed(CoreFaithAndLovePrimerData.pillars) { idx, pillar ->
                            FilterChip(
                                selected = selectedIdx == idx,
                                onClick = { selectedIdx = idx },
                                label = { Text(if (isEs) pillar.chipEs else pillar.chipEn) },
                                modifier = Modifier.testTag("faith_primer_chip_${pillar.id}")
                            )
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.35f),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = if (isEs) active.headingEs else active.headingEn,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = if (isEs) active.summaryEs else active.summaryEn,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (isEs) active.scriptureEs else active.scriptureEn,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.SemiBold,
                                color = MaterialTheme.colorScheme.secondary
                            )
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilledTonalButton(
                            onClick = {
                                val text = if (isEs) {
                                    "${active.headingEs}. ${active.summaryEs} ${active.scriptureEs}"
                                } else {
                                    "${active.headingEn}. ${active.summaryEn} ${active.scriptureEn}"
                                }
                                onSpeak(audioId, text, VoiceProfile.Narrator)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("faith_primer_listen_button")
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                if (isSpeaking) (if (isEs) "Detener" else "Stop")
                                else (if (isEs) "Escuchar" else "Listen")
                            )
                        }
                        OutlinedButton(
                            onClick = onOpenEarthCare,
                            modifier = Modifier
                                .weight(1f)
                                .testTag("faith_primer_earth_button")
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Public,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(if (isEs) "Cuidar la Tierra" else "Love & Earth")
                        }
                    }
                }
            }
        }
    }
}
