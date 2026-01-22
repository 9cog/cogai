.class final Lece;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field static final a:Lheb;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    new-instance v1, Lheb;

    .line 7
    .line 8
    const-string v2, "Odi__enable_clipboard_entity_type_logging"

    .line 9
    .line 10
    invoke-direct {v1, v2, v0}, Lheb;-><init>(Ljava/lang/String;Ljava/lang/Boolean;)V

    .line 11
    .line 12
    .line 13
    sput-object v1, Lece;->a:Lheb;

    .line 14
    .line 15
    return-void
    .line 16
    .line 17
    .line 18
.end method
