.class public final Lbwo;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Lheg;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lheg;

    .line 2
    .line 3
    const-string v1, "Autofill__model_url"

    .line 4
    .line 5
    const-string v2, "https://www.gstatic.com/device_personalization_services/models/manifest_autofill_%d.json"

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Lheg;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    .line 9
    .line 10
    sput-object v0, Lbwo;->a:Lheg;

    .line 11
    .line 12
    return-void
    .line 13
    .line 14
    .line 15
    .line 16
    .line 17
    .line 18
.end method
