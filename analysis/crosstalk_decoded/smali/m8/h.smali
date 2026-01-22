.class public final Lm8/h;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ln8/h0;

.field public static final b:Ln8/h0;

.field public static final c:Ln8/h0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ln8/h0;

    const-string v1, "NULL"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lm8/h;->a:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "UNINITIALIZED"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lm8/h;->b:Ln8/h0;

    new-instance v0, Ln8/h0;

    const-string v1, "DONE"

    invoke-direct {v0, v1}, Ln8/h0;-><init>(Ljava/lang/String;)V

    sput-object v0, Lm8/h;->c:Ln8/h0;

    return-void
.end method
