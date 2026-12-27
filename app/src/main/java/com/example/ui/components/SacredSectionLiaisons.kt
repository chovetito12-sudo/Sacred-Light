package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.VolumeUp
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Stop
import androidx.compose.material.icons.rounded.Tune
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.R
import com.example.data.model.SaintVoiceCatalog
import com.example.data.model.UserPreferencesState
import com.example.media.VoiceProfile

/**
 * Sacred Section Liaisons — gentle, optional patron guides with bespoke portraits,
 * matching section aesthetics, and dedicated bilingual (EN & ES) voices.
 * Every Liaison can be individually toggled or completely removed anytime in Settings.
 */
enum class SacredLiaisonId(
    val id: String,
    val nameEn: String,
    val nameEs: String,
    val sectionEn: String,
    val sectionEs: String,
    val roleBadgeEn: String,
    val roleBadgeEs: String,
    val greetingEn: String,
    val greetingEs: String,
    val askPromptEn: String,
    val askPromptEs: String,
    val voiceSignatureId: String,
    @DrawableRes val avatarRes: Int,
    val useSerif: Boolean = true
) {
    OUR_LADY_GUADALUPE(
        id = "liaison_guadalupe",
        nameEn = "Our Lady of Guadalupe",
        nameEs = "Nuestra Señora de Guadalupe",
        sectionEn = "Catechism & Faith Formation",
        sectionEs = "Catecismo y Formación en la Fe",
        roleBadgeEn = "Catechism Liaison • Star of Evangelization",
        roleBadgeEs = "Guía del Catecismo • Estrella de la Evangelización",
        greetingEn = "“Am I not here, who am your Mother?” Welcome to the Catechism sanctuary. Let us explore the beauty of the Creed, the Sacraments, the Commandments, and prayer together with tender clarity.",
        greetingEs = "«¿No estoy yo aquí, que soy tu Madre?» Bienvenido al santuario del Catecismo. Exploremos juntos la belleza del Credo, los Sacramentos, los Mandamientos y la oración con claridad y ternura.",
        askPromptEn = "Our Lady of Guadalupe, please guide me gently through today's Catechism teaching and help me live it with love.",
        askPromptEs = "Nuestra Señora de Guadalupe, guíame con ternura en la enseñanza del Catecismo de hoy y ayúdame a vivirla con amor.",
        voiceSignatureId = "liaison_guadalupe",
        avatarRes = R.drawable.img_avatar_mary_guadalupe_1798069984540
    ),
    ST_THERESE_LISIEUX(
        id = "liaison_therese_homeschool",
        nameEn = "Saint Thérèse of Lisieux",
        nameEs = "Santa Teresita del Niño Jesús",
        sectionEn = "K–6 Family Homeschool",
        sectionEs = "Escuela en Casa K–6",
        roleBadgeEn = "Homeschool Liaison • The Little Way",
        roleBadgeEs = "Guía Escolar • El Caminito de Amor",
        greetingEn = "Bonjour, dear student and family! Remember my Little Way: do small lessons with great love. Every letter, number, science wonder, and kindness you learn today is a rose offered to God!",
        greetingEs = "¡Hola, querida familia y pequeños estudiantes! Recuerden mi Caminito: hagan cada pequeña lección con gran amor. ¡Cada letra, número y descubrimiento de hoy es una rosa ofrecida a Dios!",
        askPromptEn = "Saint Thérèse of Lisieux, share an encouraging Little Way blessing for our homeschool studies today.",
        askPromptEs = "Santa Teresita de Lisieux, danos una bendición alegre del Caminito para nuestras clases en casa hoy.",
        voiceSignatureId = "saint_therese",
        avatarRes = R.drawable.img_saint_therese_roses,
        useSerif = false
    ),
    ST_BRIDGET_SWEDEN(
        id = "liaison_bridget_home",
        nameEn = "Saint Bridget of Sweden",
        nameEs = "Santa Brígida de Suecia",
        sectionEn = "Family, Home & How-To Workshop",
        sectionEs = "Hogar, Familia y Manuales Prácticos",
        roleBadgeEn = "Home & Family Liaison • Patroness of Peaceful Homes",
        roleBadgeEs = "Guía del Hogar • Patrona de la Paz Familiar",
        greetingEn = "Peace to your hearth and household! As a wife, mother of eight, and builder of hospitable homes, I gladly walk beside you as you cook, mend, garden, build, and cultivate virtue under your roof.",
        greetingEs = "¡Paz a tu hogar y a tu mesa! Como esposa, madre de ocho hijos y guía de hogares acogedores, te acompaño con alegría mientras cocinas, reparas, cultivas y llenas tu casa de virtud.",
        askPromptEn = "Saint Bridget of Sweden, bless our family home and give us wisdom for peaceful, self-sufficient daily living.",
        askPromptEs = "Santa Brígida de Suecia, bendice nuestro hogar y danos sabiduría para una vida familiar pacífica y autosuficiente.",
        voiceSignatureId = "liaison_bridget_sweden",
        avatarRes = R.drawable.img_avatar_st_bridget_sweden
    ),
    ST_ODILIA(
        id = "liaison_odilia_library",
        nameEn = "Saint Odilia of Alsace",
        nameEs = "Santa Odilia de Alsacia",
        sectionEn = "Sacred Library & Free Books",
        sectionEs = "Biblioteca Sagrada y Libros",
        roleBadgeEn = "Library Co-Liaison • Patroness of Sight & Reading",
        roleBadgeEs = "Co-Guía de Biblioteca • Patrona de la Vista y Lectura",
        greetingEn = "May light open the eyes of your heart as you read! Welcome to our cathedral library of timeless spiritual classics, Gutenberg books, and Archive treasures—may every page bring clarity and peace.",
        greetingEs = "¡Que la luz abra los ojos de tu corazón al leer! Bienvenido a nuestra biblioteca catedralicia de clásicos espirituales y libros libres; que cada página te regale claridad y paz.",
        askPromptEn = "Saint Odilia, help me discover an inspiring spiritual classic book to read and reflect on today.",
        askPromptEs = "Santa Odilia, ayúdame a descubrir un gran libro espiritual clásico para leer y meditar hoy.",
        voiceSignatureId = "liaison_odilia",
        avatarRes = R.drawable.img_avatar_st_odilia
    ),
    ST_CLARE_ASSISI(
        id = "liaison_clare_library",
        nameEn = "Saint Clare of Assisi",
        nameEs = "Santa Clara de Asís",
        sectionEn = "Sacred Library & Free Books",
        sectionEs = "Biblioteca Sagrada y Libros",
        roleBadgeEn = "Library Co-Liaison • Radiant Mirror of Wisdom",
        roleBadgeEs = "Co-Guía de Biblioteca • Espejo Radiante de Sabiduría",
        greetingEn = "Gaze upon the Light in quiet joy! In this illuminated library, take your time with the writings of the saints, Scripture, and free ebooks—store your favorites offline to treasure wherever you go.",
        greetingEs = "¡Contempla la Luz con serena alegría! En esta biblioteca iluminada, disfruta los escritos de los santos y libros digitales gratuitos, y guárdalos sin internet para llevarlos contigo.",
        askPromptEn = "Saint Clare of Assisi, share a reflection on contemplative reading and living in God's quiet light.",
        askPromptEs = "Santa Clara de Asís, compárteme una reflexión sobre la lectura contemplativa y vivir en la luz de Dios.",
        voiceSignatureId = "liaison_clare_assisi",
        avatarRes = R.drawable.img_avatar_st_clare_assisi
    ),
    ST_BENEDICT_LABRE(
        id = "liaison_labre_earth",
        nameEn = "Saint Benedict Joseph Labre",
        nameEs = "San José Benito Labre",
        sectionEn = "Earth Stewardship & Creation",
        sectionEs = "Cuidado de la Tierra y Creación",
        roleBadgeEn = "Earth Liaison • Humble French Pilgrim of Creation",
        roleBadgeEs = "Guía de la Tierra • Humilde Peregrino Francés",
        greetingEn = "Bonjour, my friend! Walking thousands of miles beneath God's open sky taught me that the forests, clean rivers, soil, and every living creature are a sacred cathedral. Let us care gently for our Common Home.",
        greetingEs = "¡Bonjour, querido amigo! Caminar miles de kilómetros bajo el cielo abierto de Dios me enseñó que los bosques, ríos limpios, la tierra y cada criatura son una catedral sagrada. Cuidemos con humildad nuestra Casa Común.",
        askPromptEn = "Saint Benedict Joseph Labre, inspire me with humble gratitude for God's creation and simple ways to care for the Earth.",
        askPromptEs = "San José Benito Labre, inspírame gratitud humilde por la creación de Dios y formas sencillas de cuidar la Tierra.",
        voiceSignatureId = "liaison_benedict_labre",
        avatarRes = R.drawable.img_avatar_st_benedict_labre
    ),
    ST_MARY_MAGDALENE(
        id = "liaison_magdalene_museum",
        nameEn = "Saint Mary Magdalene",
        nameEs = "Santa María Magdalena",
        sectionEn = "Sacred Art & Relics Museum",
        sectionEs = "Museo de Arte Sacro y Reliquias",
        roleBadgeEn = "Art & Museum Liaison • Witness of Beauty & Resurrection",
        roleBadgeEs = "Guía del Museo • Testigo de la Belleza y Resurrección",
        greetingEn = "Welcome to the cathedral gallery of sacred art and relics. Every brushstroke, statue, icon, and reliquary remembers the dawn when Love conquered darkness—pause, zoom in, and let beauty lift your soul.",
        greetingEs = "Bienvenido a la galería catedralicia de arte sacro y reliquias. Cada pincelada, escultura, ícono y relicario recuerda el alba en que el Amor venció la oscuridad; contempla con calma y deja que la belleza eleve tu alma.",
        askPromptEn = "Saint Mary Magdalene, guide my heart to contemplate the sacred artwork and relics in the museum today.",
        askPromptEs = "Santa María Magdalena, guía mi corazón para contemplar el arte sacro y las reliquias del museo hoy.",
        voiceSignatureId = "liaison_mary_magdalene",
        avatarRes = R.drawable.img_avatar_st_mary_magdalene
    ),
    INFANT_JESUS(
        id = "liaison_infant_jesus_kids",
        nameEn = "Infant Jesus (Divino Niño)",
        nameEs = "Divino Niño Jesús",
        sectionEn = "Kids Garden & Storybook Play",
        sectionEs = "Jardín Infantil y Cuentos",
        roleBadgeEn = "Kids Garden Friend • Joyful Boy's Voice",
        roleBadgeEs = "Amigo del Jardín Infantil • Voz Alegre de Niño",
        greetingEn = "Hi friends! I am so happy to play, sing, and read Bible stories with you in our sunny garden! Let's be kind, brave, and cheerful together today—you are always loved!",
        greetingEs = "¡Hola amiguitos! ¡Qué alegría jugar, cantar y escuchar historias de la Biblia juntos en nuestro jardín soleado! Seamos amables, valientes y alegres hoy—¡Dios te ama muchísimo!",
        askPromptEn = "Dear Infant Jesus, tell me a cheerful, kid-friendly blessing and short story about kindness today!",
        askPromptEs = "¡Querido Divino Niño Jesús, cuéntame una bendición alegre y una breve historia de bondad para niños hoy!",
        voiceSignatureId = "liaison_infant_jesus",
        avatarRes = R.drawable.img_avatar_infant_jesus,
        useSerif = false
    ),
    ARCHANGEL_GABRIEL_ANGELS(
        id = "liaison_angel_celestial",
        nameEn = "Archangel Gabriel • Heavenly Liaison",
        nameEs = "Arcángel Gabriel • Guía Celestial",
        sectionEn = "Angels, Choirs & Heavenly Messengers",
        sectionEs = "Ángeles, Coros y Mensajeros Celestiales",
        roleBadgeEn = "Angels Sanctuary Liaison • Messenger of God's Light",
        roleBadgeEs = "Guía de los Ángeles • Mensajero de la Luz de Dios",
        greetingEn = "Peace and radiant joy to you! Do not be afraid—welcome to the Sanctuary of the Holy Angels. Here you will discover all nine heavenly choirs, both known named angels and unnamed biblical messengers who watch over God's children in quiet love.",
        greetingEs = "¡Paz y alegría radiante contigo! No temas—bienvenido al Santuario de los Santos Ángeles. Aquí descubrirás los nueve coros celestiales, los ángeles con nombre conocido y los mensajeros bíblicos anónimos que cuidan con amor a los hijos de Dios.",
        askPromptEn = "Archangel Gabriel, please share a comforting reflection about God's holy angels and how our guardian angels walk gently beside us.",
        askPromptEs = "Arcángel Gabriel, compárteme una reflexión consoladora sobre los santos ángeles de Dios y cómo nuestro ángel de la guarda nos acompaña.",
        voiceSignatureId = "liaison_angel_celestial",
        avatarRes = R.drawable.img_avatar_angel_celestial_liaison,
        useSerif = true
    );

    fun toVoiceProfile(isEs: Boolean): VoiceProfile = VoiceProfile.Saint(
        signature = SaintVoiceCatalog.forSaint(voiceSignatureId),
        saintName = if (isEs) nameEs else nameEn
    )
}

@Composable
fun SectionLiaisonCard(
    liaison: SacredLiaisonId,
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    onOpenSettings: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    if (!prefs.isLiaisonEnabled(liaison.id)) return

    val speakKey = "liaison_greet_${liaison.id}"
    val isSpeaking = speakingId == speakKey
    val displayName = if (isEs) liaison.nameEs else liaison.nameEn
    val roleBadge = if (isEs) liaison.roleBadgeEs else liaison.roleBadgeEn
    val greeting = if (isEs) liaison.greetingEs else liaison.greetingEn
    val askPrompt = if (isEs) liaison.askPromptEs else liaison.askPromptEn
    val voiceProfile = liaison.toVoiceProfile(isEs)
    val previewPainter = if (LocalInspectionMode.current) painterResource(liaison.avatarRes) else null

    Card(
        shape = RoundedCornerShape(if (liaison.useSerif) 18.dp else 26.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        ),
        border = BorderStroke(
            width = if (liaison.useSerif) 1.2.dp else 2.dp,
            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
        ),
        modifier = modifier
            .fillMaxWidth()
            .testTag("section_liaison_card_${liaison.id}")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(72.dp)
                        .clip(CircleShape)
                        .border(
                            width = 2.5.dp,
                            color = MaterialTheme.colorScheme.secondary,
                            shape = CircleShape
                        )
                ) {
                    AsyncImage(
                        model = liaison.avatarRes,
                        contentDescription = displayName,
                        placeholder = previewPainter,
                        error = previewPainter,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer,
                        shape = RoundedCornerShape(50)
                    ) {
                        Text(
                            text = roleBadge,
                            style = MaterialTheme.typography.labelSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSecondaryContainer,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                        )
                    }
                    Text(
                        text = displayName,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontFamily = if (liaison.useSerif) FontFamily.Serif else FontFamily.SansSerif
                        ),
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = if (isEs) voiceProfile.voiceTagEs else voiceProfile.voiceTagEn,
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            }

            Text(
                text = greeting,
                style = MaterialTheme.typography.bodySmall,
                fontStyle = if (liaison.useSerif) FontStyle.Italic else FontStyle.Normal,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilledTonalButton(
                    onClick = { onSpeak(speakKey, greeting, voiceProfile) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("liaison_speak_btn_${liaison.id}")
                ) {
                    Icon(
                        imageVector = if (isSpeaking) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = if (isSpeaking) {
                            if (isEs) " Detener" else " Stop"
                        } else {
                            if (isEs) " Escuchar Voz" else " Hear Voice"
                        },
                        maxLines = 1
                    )
                }
                OutlinedButton(
                    onClick = { onAskCompanion(askPrompt) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("liaison_ask_btn_${liaison.id}")
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (isEs) " Conversar" else " Converse",
                        maxLines = 1
                    )
                }
            }

            if (onOpenSettings != null) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("liaison_settings_btn_${liaison.id}")
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Tune,
                            contentDescription = null,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = if (isEs) " Quitar / Ajustar Guías en Ajustes" else " Hide / Manage Liaisons in Settings",
                            style = MaterialTheme.typography.labelSmall
                        )
                    }
                }
            }
        }
    }
}

/**
 * Dual Cathedral Library Liaisons banner featuring BOTH Saint Odilia and Saint Clare of Assisi
 * with their own avatars and distinct feminine EN/ES voices. Respects individual Settings toggles!
 */
@Composable
fun DualLibraryLiaisonsCard(
    prefs: UserPreferencesState,
    isEs: Boolean,
    speakingId: String?,
    onSpeak: (id: String, text: String, profile: VoiceProfile) -> Unit,
    onAskCompanion: (String) -> Unit,
    onOpenSettings: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    val showOdilia = prefs.isLiaisonEnabled(SacredLiaisonId.ST_ODILIA.id)
    val showClare = prefs.isLiaisonEnabled(SacredLiaisonId.ST_CLARE_ASSISI.id)
    if (!showOdilia && !showClare) return

    if (showOdilia && !showClare) {
        SectionLiaisonCard(
            liaison = SacredLiaisonId.ST_ODILIA,
            prefs = prefs,
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak,
            onAskCompanion = onAskCompanion,
            onOpenSettings = onOpenSettings,
            modifier = modifier
        )
        return
    }
    if (!showOdilia && showClare) {
        SectionLiaisonCard(
            liaison = SacredLiaisonId.ST_CLARE_ASSISI,
            prefs = prefs,
            isEs = isEs,
            speakingId = speakingId,
            onSpeak = onSpeak,
            onAskCompanion = onAskCompanion,
            onOpenSettings = onOpenSettings,
            modifier = modifier
        )
        return
    }

    val odilia = SacredLiaisonId.ST_ODILIA
    val clare = SacredLiaisonId.ST_CLARE_ASSISI
    val odiliaKey = "liaison_greet_${odilia.id}"
    val clareKey = "liaison_greet_${clare.id}"
    val odiliaPreview = if (LocalInspectionMode.current) painterResource(odilia.avatarRes) else null
    val clarePreview = if (LocalInspectionMode.current) painterResource(clare.avatarRes) else null

    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.94f)
        ),
        border = BorderStroke(1.2.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.6f)),
        modifier = modifier
            .fillMaxWidth()
            .testTag("dual_library_liaisons_card")
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                color = MaterialTheme.colorScheme.secondaryContainer,
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = if (isEs) {
                        "Guías de la Biblioteca Catedralicia • Santa Odilia y Santa Clara de Asís"
                    } else {
                        "Cathedral Library Liaisons • Saint Odilia & Saint Clare of Assisi"
                    },
                    style = MaterialTheme.typography.labelSmall,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 3.dp)
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.Top
            ) {
                // Saint Odilia column
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .clip(CircleShape)
                            .border(2.dp, MaterialTheme.colorScheme.secondary, CircleShape)
                    ) {
                        AsyncImage(
                            model = odilia.avatarRes,
                            contentDescription = if (isEs) odilia.nameEs else odilia.nameEn,
                            placeholder = odiliaPreview,
                            error = odiliaPreview,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Text(
                        text = if (isEs) odilia.nameEs else odilia.nameEn,
                        style = MaterialTheme.typography.labelLarge.copy(fontFamily = FontFamily.Serif),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) "Patrona de la Lectura" else "Patroness of Sight & Reading",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FilledTonalButton(
                        onClick = {
                            onSpeak(
                                odiliaKey,
                                if (isEs) odilia.greetingEs else odilia.greetingEn,
                                odilia.toVoiceProfile(isEs)
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("liaison_speak_btn_${odilia.id}")
                    ) {
                        Icon(
                            imageVector = if (speakingId == odiliaKey) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (speakingId == odiliaKey) {
                                if (isEs) " Parar" else " Stop"
                            } else {
                                if (isEs) " Odilia" else " Hear Odilia"
                            },
                            maxLines = 1
                        )
                    }
                }

                // Saint Clare of Assisi column
                Column(
                    modifier = Modifier.weight(1f),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(68.dp)
                            .clip(CircleShape)
                            .border(2.dp, MaterialTheme.colorScheme.primary, CircleShape)
                    ) {
                        AsyncImage(
                            model = clare.avatarRes,
                            contentDescription = if (isEs) clare.nameEs else clare.nameEn,
                            placeholder = clarePreview,
                            error = clarePreview,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                    }
                    Text(
                        text = if (isEs) clare.nameEs else clare.nameEn,
                        style = MaterialTheme.typography.labelLarge.copy(fontFamily = FontFamily.Serif),
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = if (isEs) "Luz Contemplativa" else "Contemplative Light",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    FilledTonalButton(
                        onClick = {
                            onSpeak(
                                clareKey,
                                if (isEs) clare.greetingEs else clare.greetingEn,
                                clare.toVoiceProfile(isEs)
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("liaison_speak_btn_${clare.id}")
                    ) {
                        Icon(
                            imageVector = if (speakingId == clareKey) Icons.Rounded.Stop else Icons.AutoMirrored.Rounded.VolumeUp,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = if (speakingId == clareKey) {
                                if (isEs) " Parar" else " Stop"
                            } else {
                                if (isEs) " Clara" else " Hear Clare"
                            },
                            maxLines = 1
                        )
                    }
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = { onAskCompanion(if (isEs) odilia.askPromptEs else odilia.askPromptEn) },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("liaison_ask_btn_library_dual")
                ) {
                    Icon(Icons.Rounded.AutoAwesome, contentDescription = null, modifier = Modifier.size(16.dp))
                    Text(if (isEs) " Recomendar Libro" else " Recommend Book", maxLines = 1)
                }
                if (onOpenSettings != null) {
                    OutlinedButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("liaison_settings_btn_library_dual")
                    ) {
                        Icon(Icons.Rounded.Tune, contentDescription = null, modifier = Modifier.size(14.dp))
                        Text(if (isEs) " Ajustes" else " Settings", maxLines = 1)
                    }
                }
            }
        }
    }
}
