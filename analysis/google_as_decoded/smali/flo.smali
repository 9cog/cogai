.class public final Lflo;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Llph;

.field public static final b:Llph;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-string v0, "AiAiMatchmaker"

    .line 2
    .line 3
    invoke-static {v0}, Llph;->o(Ljava/lang/String;)Llph;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    sput-object v0, Lflo;->a:Llph;

    .line 8
    .line 9
    const-string v0, "AiAiAssist"

    .line 10
    .line 11
    invoke-static {v0}, Llph;->o(Ljava/lang/String;)Llph;

    .line 12
    .line 13
    .line 14
    move-result-object v0

    .line 15
    sput-object v0, Lflo;->b:Llph;

    .line 16
    .line 17
    return-void
    .line 18
.end method
