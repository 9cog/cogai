.class public final Lvo;
.super Ljava/lang/Object;
.source "PG"


# static fields
.field public static final a:Ldoe;

.field public static final b:Ldoe;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ldoe;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Ldoe;-><init>(Z)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lvo;->a:Ldoe;

    .line 8
    .line 9
    new-instance v0, Ldoe;

    .line 10
    .line 11
    const/4 v1, 0x1

    .line 12
    invoke-direct {v0, v1}, Ldoe;-><init>(Z)V

    .line 13
    .line 14
    .line 15
    sput-object v0, Lvo;->b:Ldoe;

    .line 16
    .line 17
    return-void
    .line 18
.end method
