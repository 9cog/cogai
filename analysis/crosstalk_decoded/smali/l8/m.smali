.class public final Ll8/m;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ln8/h0;

.field private static final b:Ln8/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ln8/h0;

    const-string v1, "NONE"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Ll8/m;->a:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "PENDING"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Ll8/m;->b:Ln8/h0;

    return-void
.end method

.method public static final a(Ljava/lang/Object;)Ll8/j;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(TT;)",
            "Ll8/j<",
            "TT;>;"
        }
    .end annotation

    new-instance v0, Ll8/l;

    if-nez p0, :cond_0

    sget-object p0, Lm8/h;->a:Ln8/h0;

    :cond_0
    invoke-direct {v0, p0}, Ll8/l;-><init>(Ljava/lang/Object;)V

    return-object v0
.end method

.method public static final synthetic b()Ln8/h0;
    .locals 1

    sget-object v0, Ll8/m;->a:Ln8/h0;

    return-object v0
.end method

.method public static final synthetic c()Ln8/h0;
    .locals 1

    sget-object v0, Ll8/m;->b:Ln8/h0;

    return-object v0
.end method
