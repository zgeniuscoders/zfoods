package cd.zgeniuscoders.zfoods.core.domain.enums

import cd.zgeniuscoders.zfoods.core.utils.Error

enum class NetworkError : Error {
    UNAUTHORIZE,
    CONFLICT,
    REQUEST_TIMEOUT,
    PAYLOAD_TOO_LARGE,
    UNPROCESSING,
    INTERNAL_SERVER_ERROR,
    FORBIDDEN,
    NO_INTERNET,
    UNRESOLVED_ADDRESS,
    SERIALIZATION_ERROR,
}

fun NetworkError.getMessage(): String {
    return when (this) {
        NetworkError.UNAUTHORIZE -> "Votre session a expiré ou vous n’êtes pas autorisé. Veuillez vous reconnecter."
        NetworkError.CONFLICT -> "Un conflit est survenu. Veuillez réessayer."
        NetworkError.REQUEST_TIMEOUT -> "Le délai de la requête a été dépassé. Vérifiez votre connexion et réessayez."
        NetworkError.PAYLOAD_TOO_LARGE -> "Les données envoyées sont trop volumineuses."
        NetworkError.UNPROCESSING -> "La requête ne peut pas être traitée. Vérifiez les informations envoyées."
        NetworkError.INTERNAL_SERVER_ERROR -> "Une erreur interne est survenue. Veuillez réessayer plus tard."
        NetworkError.FORBIDDEN -> "Vous n’avez pas la permission d’accéder à cette ressource."
        NetworkError.NO_INTERNET -> "Pas de connexion Internet. Vérifiez votre réseau et réessayez."
        NetworkError.UNRESOLVED_ADDRESS -> "Impossible de se connecter au serveur. Vérifiez l’adresse ou votre connexion."
        NetworkError.SERIALIZATION_ERROR -> "Erreur lors du traitement des données. Veuillez réessayer plus tard."
    }
}

data class NetworkErrorWithData<T>(
    val error: NetworkError,
    val data: T? = null
) : Error