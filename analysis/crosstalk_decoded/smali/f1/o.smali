.class final Lf1/o;
.super Lf1/n;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lf1/n<",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# static fields
.field public static final a:Lf1/o;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lf1/o;

    invoke-direct {v0}, Lf1/o;-><init>()V

    sput-object v0, Lf1/o;->a:Lf1/o;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lf1/n;-><init>(Lkotlin/jvm/internal/g;)V

    return-void
.end method
