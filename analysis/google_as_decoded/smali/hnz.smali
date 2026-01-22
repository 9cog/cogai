.class public final Lhnz;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Licq;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private static final b:Lhie;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lhny;

    .line 2
    .line 3
    invoke-direct {v0}, Lhny;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lhnz;->b:Lhie;

    .line 7
    .line 8
    new-instance v1, Licq;

    .line 9
    .line 10
    const-string v2, "Phenotype.API"

    .line 11
    .line 12
    invoke-direct {v1, v2, v0}, Licq;-><init>(Ljava/lang/String;Lhie;)V

    .line 13
    .line 14
    .line 15
    sput-object v1, Lhnz;->a:Licq;

    .line 16
    .line 17
    return-void
    .line 18
.end method
