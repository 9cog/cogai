.class public final synthetic Ls2/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls2/m0$b;


# instance fields
.field public final synthetic a:J

.field public final synthetic b:Lk2/o;


# direct methods
.method public synthetic constructor <init>(JLk2/o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Ls2/n;->a:J

    iput-object p3, p0, Ls2/n;->b:Lk2/o;

    return-void
.end method


# virtual methods
.method public final apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-wide v0, p0, Ls2/n;->a:J

    iget-object v2, p0, Ls2/n;->b:Lk2/o;

    check-cast p1, Landroid/database/sqlite/SQLiteDatabase;

    invoke-static {v0, v1, v2, p1}, Ls2/m0;->r(JLk2/o;Landroid/database/sqlite/SQLiteDatabase;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
